import org.jspecify.annotations.NullMarked;

@NullMarked
module guesscharts.domain {
    requires org.jsoup;
    requires org.jspecify;

    exports guesscharts.parser;
    exports guesscharts.parser.swiss;
    exports guesscharts.parser.uk;
}