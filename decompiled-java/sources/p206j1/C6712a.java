package p206j1;

import android.media.AudioFormat;
import android.media.AudioRecord;

/* JADX INFO: renamed from: j1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6712a {
    /* JADX INFO: renamed from: a */
    public static AudioRecord m28544a(AudioRecord.Builder builder) {
        return builder.build();
    }

    /* JADX INFO: renamed from: b */
    public static AudioRecord.Builder m28545b() {
        return new AudioRecord.Builder();
    }

    /* JADX INFO: renamed from: c */
    public static void m28546c(AudioRecord.Builder builder, AudioFormat audioFormat) {
        builder.setAudioFormat(audioFormat);
    }

    /* JADX INFO: renamed from: d */
    public static void m28547d(AudioRecord.Builder builder, int i10) {
        builder.setAudioSource(i10);
    }

    /* JADX INFO: renamed from: e */
    public static void m28548e(AudioRecord.Builder builder, int i10) {
        builder.setBufferSizeInBytes(i10);
    }
}
