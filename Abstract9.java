package DAY6;


class File {
    final int maxSize = 100;
    int size = 50;

    void validate() {
        System.out.println("File Validated");
    }
}

class Image extends File {
    void cost() {
        System.out.println("Image Cost: " + (size * 2));
    }
}

class Video extends File {
    void cost() {
        System.out.println("Video Cost: " + (size * 3));
    }
}

class Document extends File {
    void cost() {
        System.out.println("Document Cost: " + size);
    }
}

public class Abstract9 {
    public static void main(String[] args) {

        Image i = new Image();
        Video v = new Video();
        Document d = new Document();

        i.validate();
        i.cost();

        v.validate();
        v.cost();

        d.validate();
        d.cost();
    }
}
