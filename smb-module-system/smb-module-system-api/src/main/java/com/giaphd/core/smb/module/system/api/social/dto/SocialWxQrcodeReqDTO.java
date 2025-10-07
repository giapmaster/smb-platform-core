package com.giaphd.core.smb.module.system.api.social.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

/**
 * @see <a href="https://developers.weixin.qq.com/miniprogram/dev/OpenApiDoc/qrcode-link/qr-code/getUnlimitedQRCode.html">Get unlimited applet code</a>
 */
@Schema(description = "RPC Serve - Get the applet code Request DTO")
@Data
public class SocialWxQrcodeReqDTO {

    /**
     * The page path cannot carry parameters (please place the parameterssceneIn the field)
     */
    public static final String SCENE = "";
    /**
     * QR code width
     */
    public static final Integer WIDTH = 430;
    /**
     * Automatically configure line colors. If the color is still black, it means that the main color is not recommended.
     */
    public static final Boolean AUTO_COLOR = true;
    /**
     * examine page Does it exist
     */
    public static final Boolean CHECK_PATH = true;
    /**
     * Do you need a transparent background
     *
     * hyaline for true When generating a transparent background code
     */
    public static final Boolean HYALINE = true;

    @Schema(description = "Scene", requiredMode = Schema.RequiredMode.REQUIRED, example = "1001")
    @NotEmpty(message = "Scenecannotfornull")
    private String scene;

    @Schema(description = "Page path", requiredMode = Schema.RequiredMode.REQUIRED, example = "pages/goods/index")
    @NotEmpty(message = "Page pathcannotfornull")
    private String path;

    @Schema(description = "QR code width", example = "430")
    private Integer width;

    @Schema(description = "Do you need a transparent background", example = "true")
    private Boolean autoColor;

    @Schema(description = "whetherexamine page Does it exist", example = "true")
    private Boolean checkPath;

    @Schema(description = "Do you need a transparent background", example = "true")
    private Boolean hyaline;

}
