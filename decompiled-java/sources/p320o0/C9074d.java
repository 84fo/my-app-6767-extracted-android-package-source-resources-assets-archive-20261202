package p320o0;

import android.media.CamcorderProfile;
import java.util.ArrayList;
import java.util.List;
import p297n0.InterfaceC8442a2;

/* JADX INFO: renamed from: o0.d */
/* JADX INFO: loaded from: classes.dex */
public class C9074d {
    /* JADX INFO: renamed from: a */
    public static InterfaceC8442a2 m37096a(CamcorderProfile camcorderProfile) {
        return InterfaceC8442a2.b.m34700h(camcorderProfile.duration, camcorderProfile.fileFormat, m37097b(camcorderProfile), m37098c(camcorderProfile));
    }

    /* JADX INFO: renamed from: b */
    public static List<InterfaceC8442a2.a> m37097b(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.audioCodec;
        arrayList.add(InterfaceC8442a2.a.m34693a(i10, InterfaceC8442a2.m34692g(i10), camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels, InterfaceC8442a2.m34690c(camcorderProfile.audioCodec)));
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static List<InterfaceC8442a2.c> m37098c(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.videoCodec;
        arrayList.add(InterfaceC8442a2.c.m34701a(i10, InterfaceC8442a2.m34691d(i10), camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
        return arrayList;
    }
}
