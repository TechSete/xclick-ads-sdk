package tech.techsete.xclickads_sdk.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.core.io.Resource;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAdRequest {
    private String name;
    private String link;
    private String media;
    private Resource file;
}
