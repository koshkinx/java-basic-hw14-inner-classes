package app;

public class ConsolePrinter implements Printer {

    @Override
    public void print(Message message) {

        if (message == null) {
            System.out.println("Повідомлення відсутнє.");
            return;
        }

        String text = message.getText();
        String sender = message.getSender();

        if (text == null && sender == null) {
            Printer anonymousPrinter = new Printer() {
                @Override
                public void print(Message m) {
                    System.out.println(
                            "Опрацьовується пусте повідомлення від анонімного користувача..."
                    );
                }
            };

            anonymousPrinter.print(message);
            return;
        }

        if (sender == null || sender.isEmpty()) {
            System.out.println(
                    "Анонімний користувач відправив повідомлення: " + text
            );
        } else {
            System.out.println(
                    "Користувач " + sender + " відправив повідомлення: " + text
            );
        }
    }


    public static class Message {

        private String text;
        private String sender;

        public Message(String text, String sender) {
            this.text = text;
            this.sender = sender;
        }

        public String getText() {
            return text;
        }

        public String getSender() {
            return sender;
        }

        public void setText(String text) {
            this.text = text;
        }

        public void setSender(String sender) {
            this.sender = sender;
        }
    }
}
