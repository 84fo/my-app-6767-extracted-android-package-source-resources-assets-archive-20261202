package p283m1;

import android.media.MediaCodecInfo;
import java.util.Objects;

/* JADX INFO: renamed from: m1.b */
/* JADX INFO: loaded from: classes.dex */
public class C7795b extends AbstractC7812g1 implements InterfaceC7809f1 {

    /* JADX INFO: renamed from: c */
    public final MediaCodecInfo.AudioCapabilities f29554c;

    public C7795b(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.AudioCapabilities audioCapabilities = this.f29614b.getAudioCapabilities();
        Objects.requireNonNull(audioCapabilities);
        this.f29554c = audioCapabilities;
    }
}
