package cleancode.functions.arguments;

public class PostFactoryAfter {

    public Post create(PostForm form) {
        return new Post(form.author(), form.caption(), form.imageUrl(), form.location(),
                form.commentsEnabled(), form.hideLikeCount());
    }
}
