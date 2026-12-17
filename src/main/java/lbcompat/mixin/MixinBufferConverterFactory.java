package lbcompat.mixin;

import okio.Buffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Copies the buffer retrofit's request converter hands on, through a method every okio declares.
 * {@code Buffer.copy} arrived in okio 2.0, while {@code clone} exists in both.
 *
 * <p>Kept apart from {@link MixinRequestBodyExtensions} because the read sits in a static lambda
 * here, which takes a static handler, while the one there is an instance method.
 */
@Pseudo
@Mixin(targets = "net.ccbluex.liquidbounce.api.converters.BufferConverterFactory", remap = false)
public abstract class MixinBufferConverterFactory {

    @Redirect(
        method = "requestBodyConverter$lambda$0",
        at = @At(value = "INVOKE", target = "Lokio/Buffer;copy()Lokio/Buffer;"),
        require = 0
    )
    private static Buffer lbcompat$copyBuffer(Buffer buffer) {
        return buffer.clone();
    }
}
