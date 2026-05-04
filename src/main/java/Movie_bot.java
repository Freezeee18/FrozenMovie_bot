import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class Movie_bot extends TelegramLongPollingBot {

    private static final String BOT_TOKEN = System.getenv("8627967297:AAHs6eHBG5UoUfKGDOb5iTKNm4YHL_oVkHE");
    private static final String BOT_USERNAME = "FrozenMovie_bot"; // замените на свой username

    @Override
    public String getBotToken() {
        return BOT_TOKEN;
    }

    @Override
    public String getBotUsername() {
        return BOT_USERNAME;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String userMessage = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            SendMessage message = new SendMessage();
            message.setChatId(chatId);
            message.setText("Вы написали: " + userMessage);

            try {
                execute(message);
                System.out.println("Отправлено: " + userMessage);
            } catch (TelegramApiException e) {
                System.out.println("Ошибка при отправке:");
                e.printStackTrace();
            }
        }
    }
}