package rw;

import android.media.audiofx.AudioEffect;
import android.os.Build;
import java.util.List;
import java.util.UUID;
import org.webrtc.Logging;

/* JADX INFO: renamed from: rw.a */
/* JADX INFO: loaded from: classes2.dex */
public class C10848a {

    /* JADX INFO: renamed from: a */
    public static final UUID f40191a = UUID.fromString("bb392ec0-8d4d-11e0-a896-0002a5d5c51b");

    /* JADX INFO: renamed from: b */
    public static final UUID f40192b = UUID.fromString("c06c8400-8e06-11e0-9cb6-0002a5d5c51b");

    /* JADX INFO: renamed from: c */
    public static AudioEffect.Descriptor[] f40193c;

    /* JADX INFO: renamed from: a */
    public static boolean m42723a() {
        boolean z10 = (!m42729g() || C10850c.m42752r() || m42726d() || m42728f()) ? false : true;
        Logging.m39180b("WebRtcAudioEffects", "canUseAcousticEchoCanceler: " + z10);
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42724b() {
        boolean z10 = (!m42734l() || C10850c.m42753s() || m42731i() || m42733k()) ? false : true;
        Logging.m39180b("WebRtcAudioEffects", "canUseNoiseSuppressor: " + z10);
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public static AudioEffect.Descriptor[] m42725c() {
        AudioEffect.Descriptor[] descriptorArr = f40193c;
        if (descriptorArr != null) {
            return descriptorArr;
        }
        AudioEffect.Descriptor[] descriptorArrQueryEffects = AudioEffect.queryEffects();
        f40193c = descriptorArrQueryEffects;
        return descriptorArrQueryEffects;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m42726d() {
        List<String> listM42737c = C10850c.m42737c();
        String str = Build.MODEL;
        boolean zContains = listM42737c.contains(str);
        if (zContains) {
            Logging.m39182d("WebRtcAudioEffects", str + " is blacklisted for HW AEC usage!");
        }
        return zContains;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m42727e() {
        return m42730h(AudioEffect.EFFECT_TYPE_AEC);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m42728f() {
        for (AudioEffect.Descriptor descriptor : m42725c()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_AEC) && descriptor.uuid.equals(f40191a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m42729g() {
        return m42727e();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m42730h(UUID uuid) {
        AudioEffect.Descriptor[] descriptorArrM42725c = m42725c();
        if (descriptorArrM42725c == null) {
            return false;
        }
        for (AudioEffect.Descriptor descriptor : descriptorArrM42725c) {
            if (descriptor.type.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m42731i() {
        List<String> listM42738d = C10850c.m42738d();
        String str = Build.MODEL;
        boolean zContains = listM42738d.contains(str);
        if (zContains) {
            Logging.m39182d("WebRtcAudioEffects", str + " is blacklisted for HW NS usage!");
        }
        return zContains;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m42732j() {
        return m42730h(AudioEffect.EFFECT_TYPE_NS);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m42733k() {
        for (AudioEffect.Descriptor descriptor : m42725c()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_NS) && descriptor.uuid.equals(f40192b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m42734l() {
        return m42732j();
    }
}
