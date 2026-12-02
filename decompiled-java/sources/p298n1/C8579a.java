package p298n1;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.LruCache;
import java.io.IOException;
import p283m1.C7824k1;
import p283m1.InterfaceC7831n;

/* JADX INFO: renamed from: n1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8579a {

    /* JADX INFO: renamed from: a */
    public static final LruCache<String, MediaCodecInfo> f32806a = new LruCache<>(10);

    /* JADX INFO: renamed from: a */
    public static MediaCodec m35280a(String str) throws C7824k1 {
        try {
            return MediaCodec.createEncoderByType(str);
        } catch (IOException | IllegalArgumentException e10) {
            throw new C7824k1(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static MediaCodec m35281b(InterfaceC7831n interfaceC7831n) {
        return m35280a(interfaceC7831n.mo32126b());
    }

    /* JADX INFO: renamed from: c */
    public static MediaCodecInfo m35282c(String str) throws Throwable {
        MediaCodecInfo mediaCodecInfo;
        MediaCodec mediaCodecM35280a;
        LruCache<String, MediaCodecInfo> lruCache = f32806a;
        synchronized (lruCache) {
            mediaCodecInfo = lruCache.get(str);
        }
        if (mediaCodecInfo != null) {
            return mediaCodecInfo;
        }
        try {
            mediaCodecM35280a = m35280a(str);
            try {
                MediaCodecInfo codecInfo = mediaCodecM35280a.getCodecInfo();
                synchronized (lruCache) {
                    lruCache.put(str, codecInfo);
                }
                mediaCodecM35280a.release();
                return codecInfo;
            } catch (Throwable th2) {
                th = th2;
                if (mediaCodecM35280a != null) {
                    mediaCodecM35280a.release();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mediaCodecM35280a = null;
        }
    }
}
