package dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Account {

    @Builder.Default
    private final String name = "Test";
    @Builder.Default
    private final String phone = "";
    @Builder.Default
    private final String website = "";
    @Builder.Default
    private final String fax = "";
    @Builder.Default
    private final String billingStreet = "";
    @Builder.Default
    private final String billingCity = "";
    @Builder.Default
    private final String billingRegion = "";
    @Builder.Default
    private final String billingPostalCode = "";
    @Builder.Default
    private final String billingCountry = "";
    @Builder.Default
    private final boolean copyAddress = false;
    @Builder.Default
    private final String description = "";
    @Builder.Default
    private final String type = "";
    @Builder.Default
    private final String industry = "";
    @Builder.Default
    private final String revenue = "";
    @Builder.Default
    private final String employees = "";
}
