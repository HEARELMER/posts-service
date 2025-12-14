package com.example.posts.presentation.api;

import com.example.posts.application.command.CreatePostCommand;
import com.example.posts.application.query.GetPostByIdQuery;
import com.example.posts.application.service.PostApplicationService;
import com.example.posts.domain.entity.Post;
import com.example.posts.domain.exception.PostNotFoundException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.Instant;
import java.util.List;

@Path("/posts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PostResource {

    private final PostApplicationService service;

    public PostResource(PostApplicationService service) {
        this.service = service;
    }

    @POST
    public Response create(CreatePostRequest request) {
        Post created = service.create(new CreatePostCommand(request.title(), request.content()));
        return Response.status(Response.Status.CREATED)
                .entity(PostResponse.from(created))
                .build();
    }

    @GET
    public List<PostResponse> getAll() {
        return service.getAll()
                .stream()
                .map(PostResponse::from)
                .toList();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") String id) {
        try {
            Post post = service.getById(new GetPostByIdQuery(id));
            return Response.ok(PostResponse.from(post)).build();
        } catch (PostNotFoundException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse(e.getMessage()))
                    .build();
        }
    }

    /** DTO de entrada. Controller no expone la entidad de dominio. */
    public record CreatePostRequest(String title, String content) { }

    /** DTO de salida para la API. */
    public record PostResponse(String id, String title, String content, Instant createdAt) {
        public static PostResponse from(Post post) {
            return new PostResponse(
                    post.getId().toString(),
                    post.getTitle(),
                    post.getContent(),
                    post.getCreatedAt()
            );
        }
    }

    public record ErrorResponse(String message) { }
}
