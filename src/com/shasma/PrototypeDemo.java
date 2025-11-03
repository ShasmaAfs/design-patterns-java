package com.shasma;

// Used to make a copy (clone) of an existing object.
class Document implements Cloneable {
    private String title;
    private String content;

    public Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    // clone() creates a deep copy of the object
    @Override
    public Document clone() {
        return new Document(this.title, this.content);
    }

    public void show() {
        System.out.println("Title: " + title);
        System.out.println("Content: " + content);
    }
}

public class PrototypeDemo {
    public static void main(String[] args) {
        Document original = new Document("Project Plan", "This is the original document content.");
        System.out.println("Original Document:");
        original.show();

        // create a clone
        Document copy = original.clone();
        System.out.println("\nCloned Document (before change):");
        copy.show();

        // modify the clone
        copy.setTitle("Modified Project Plan");
        copy.setContent("This is the edited copy content.");

        System.out.println("\nAfter modifying the clone:");
        System.out.println("Original Document:");
        original.show();

        System.out.println("\nCloned Document:");
        copy.show();
    }
}
