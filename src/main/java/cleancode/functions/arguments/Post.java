package cleancode.functions.arguments;

public record Post(String author, String caption, String imageUrl, String location,
        boolean commentsEnabled, boolean hideLikeCount) {
}
