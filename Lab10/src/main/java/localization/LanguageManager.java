package localization;

import java.util.Locale;
import java.util.ResourceBundle;

public class LanguageManager {
    private Locale locale;
    private ResourceBundle bundle;

    public LanguageManager() {
        setLanguage("uk");
    }

    public void setLanguage(String language){
        locale = Locale.of(language);
        bundle = ResourceBundle.getBundle("location.messages", locale);
    }

    public String getMessage(String key){
        return bundle.getString(key);
    }
}
