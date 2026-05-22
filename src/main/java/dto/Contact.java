package dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Contact {

    @Builder.Default
    private final String shortAddress = "";
    @Builder.Default
    private final String firstName = "";
    @Builder.Default
    private final String lastName = "Test";
    @Builder.Default
    private final String officePhone = "";
    @Builder.Default
    private final String mobile = "";
    @Builder.Default
    private final String jobTitle = "";
    @Builder.Default
    private final String department = "";
    @Builder.Default
    private final String fax = "";
    @Builder.Default
    private final String primaryAddress = "";
    @Builder.Default
    private final String primaryCity = "";
    @Builder.Default
    private final String primaryRegion = "";
    @Builder.Default
    private final String primaryPostalCode = "";
    @Builder.Default
    private final String primaryCountry = "";
    @Builder.Default
    private final String description = "";
    @Builder.Default
    private final boolean copyAddress = false;
    @Builder.Default
    private final String leadSource = "";
}
