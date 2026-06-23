package cleancode.functions.arguments;

public record PostForm(String author, String caption, String imageUrl, String location,
        boolean commentsEnabled, boolean hideLikeCount) {
}
