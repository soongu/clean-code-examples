package cleancode.functions.arguments;

public class PostFactoryBefore {

    public Post create(String author, String caption, String imageUrl, String location,
            boolean commentsEnabled, boolean hideLikeCount) {
        return new Post(author, caption, imageUrl, location, commentsEnabled, hideLikeCount);
    }
}
