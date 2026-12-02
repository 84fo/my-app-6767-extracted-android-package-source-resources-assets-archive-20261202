package p320o0;

import android.media.EncoderProfiles;
import java.util.ArrayList;
import java.util.List;
import p297n0.InterfaceC8442a2;

/* JADX INFO: renamed from: o0.b */
/* JADX INFO: loaded from: classes.dex */
public class C9072b {
    /* JADX INFO: renamed from: a */
    public static InterfaceC8442a2 m37090a(EncoderProfiles encoderProfiles) {
        return InterfaceC8442a2.b.m34700h(encoderProfiles.getDefaultDurationSeconds(), encoderProfiles.getRecommendedFileFormat(), m37091b(encoderProfiles.getAudioProfiles()), m37092c(encoderProfiles.getVideoProfiles()));
    }

    /* JADX INFO: renamed from: b */
    public static List<InterfaceC8442a2.a> m37091b(List<EncoderProfiles.AudioProfile> list) {
        ArrayList arrayList = new ArrayList();
        for (EncoderProfiles.AudioProfile audioProfile : list) {
            arrayList.add(InterfaceC8442a2.a.m34693a(audioProfile.getCodec(), audioProfile.getMediaType(), audioProfile.getBitrate(), audioProfile.getSampleRate(), audioProfile.getChannels(), audioProfile.getProfile()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static List<InterfaceC8442a2.c> m37092c(List<EncoderProfiles.VideoProfile> list) {
        ArrayList arrayList = new ArrayList();
        for (EncoderProfiles.VideoProfile videoProfile : list) {
            arrayList.add(InterfaceC8442a2.c.m34701a(videoProfile.getCodec(), videoProfile.getMediaType(), videoProfile.getBitrate(), videoProfile.getFrameRate(), videoProfile.getWidth(), videoProfile.getHeight(), videoProfile.getProfile(), 8, 0, 0));
        }
        return arrayList;
    }
}
