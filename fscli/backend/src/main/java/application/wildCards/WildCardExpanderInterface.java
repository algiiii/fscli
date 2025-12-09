package application.wildCards;

import com.google.inject.ImplementedBy;

import java.util.List;

@ImplementedBy(WildCardExpander.class)
public interface WildCardExpanderInterface {
    List<String> expand(List<String> tokenss);

}
