package sprint;

import java.util.List;
import java.util.stream.Collectors;

public class EmailDomainExtractor {
    public List<String> extractDomains(List<String> emails) {
        return emails.stream()
                .filter(email -> {
                    int atIndex = email.indexOf('@');
                    int lastAtIndex = email.lastIndexOf('@');
                    return atIndex > 0 && atIndex == lastAtIndex && atIndex < email.length() - 1;
                })
                .map(email -> email.substring(email.indexOf('@') + 1).toLowerCase())
                .distinct()
                .collect(Collectors.toList());
    }
}
