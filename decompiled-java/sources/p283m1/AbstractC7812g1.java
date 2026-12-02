package p283m1;

import android.media.MediaCodecInfo;
import java.util.Objects;

/* JADX INFO: renamed from: m1.g1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7812g1 implements InterfaceC7809f1 {

    /* JADX INFO: renamed from: a */
    public final MediaCodecInfo f29613a;

    /* JADX INFO: renamed from: b */
    public final MediaCodecInfo.CodecCapabilities f29614b;

    public AbstractC7812g1(MediaCodecInfo mediaCodecInfo, String str) throws C7824k1 {
        this.f29613a = mediaCodecInfo;
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.f29614b = capabilitiesForType;
        } catch (RuntimeException e10) {
            throw new C7824k1("Unable to get CodecCapabilities for mime: " + str, e10);
        }
    }
}
