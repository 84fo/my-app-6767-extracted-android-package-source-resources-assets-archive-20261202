package rw;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.google.mlkit.common.MlKitException;
import java.util.Arrays;
import java.util.List;
import org.webrtc.Logging;
import p351ow.C9810a;

/* JADX INFO: renamed from: rw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10850c {

    /* JADX INFO: renamed from: a */
    public static final String[] f40194a = new String[0];

    /* JADX INFO: renamed from: b */
    public static final String[] f40195b = new String[0];

    /* JADX INFO: renamed from: c */
    public static final String[] f40196c = new String[0];

    /* JADX INFO: renamed from: d */
    public static int f40197d = 16000;

    /* JADX INFO: renamed from: e */
    public static boolean f40198e;

    /* JADX INFO: renamed from: f */
    public static boolean f40199f;

    /* JADX INFO: renamed from: g */
    public static boolean f40200g;

    /* JADX INFO: renamed from: a */
    public static boolean m42735a() {
        return Arrays.asList(f40194a).contains(Build.MODEL);
    }

    /* JADX INFO: renamed from: b */
    public static String m42736b(int i10) {
        switch (i10) {
            case 1:
                return "TYPE_BUILTIN_EARPIECE";
            case 2:
                return "TYPE_BUILTIN_SPEAKER";
            case 3:
                return "TYPE_WIRED_HEADSET";
            case 4:
                return "TYPE_WIRED_HEADPHONES";
            case 5:
                return "TYPE_LINE_ANALOG";
            case 6:
                return "TYPE_LINE_DIGITAL";
            case 7:
                return "TYPE_BLUETOOTH_SCO";
            case 8:
                return "TYPE_BLUETOOTH_A2DP";
            case 9:
                return "TYPE_HDMI";
            case 10:
                return "TYPE_HDMI_ARC";
            case 11:
                return "TYPE_USB_DEVICE";
            case 12:
                return "TYPE_USB_ACCESSORY";
            case 13:
                return "TYPE_DOCK";
            case 14:
                return "TYPE_FM";
            case 15:
                return "TYPE_BUILTIN_MIC";
            case 16:
                return "TYPE_FM_TUNER";
            case 17:
                return "TYPE_TV_TUNER";
            case MlKitException.UNSUPPORTED /* 18 */:
                return "TYPE_TELEPHONY";
            case 19:
                return "TYPE_AUX_LINE";
            case 20:
                return "TYPE_IP";
            case 21:
                return "TYPE_BUS";
            case 22:
                return "TYPE_USB_HEADSET";
            default:
                return "TYPE_UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: c */
    public static List<String> m42737c() {
        return Arrays.asList(f40195b);
    }

    /* JADX INFO: renamed from: d */
    public static List<String> m42738d() {
        return Arrays.asList(f40196c);
    }

    /* JADX INFO: renamed from: e */
    public static synchronized int m42739e() {
        return f40197d;
    }

    /* JADX INFO: renamed from: f */
    public static String m42740f() {
        return "@[name=" + Thread.currentThread().getName() + ", id=" + Thread.currentThread().getId() + "]";
    }

    /* JADX INFO: renamed from: g */
    public static boolean m42741g() {
        return C9810a.m39210a().getPackageManager().hasSystemFeature("android.hardware.microphone");
    }

    /* JADX INFO: renamed from: h */
    public static synchronized boolean m42742h() {
        return f40198e;
    }

    /* JADX INFO: renamed from: i */
    public static void m42743i(String str, AudioManager audioManager) {
        AudioDeviceInfo[] devices = audioManager.getDevices(3);
        if (devices.length == 0) {
            return;
        }
        Logging.m39180b(str, "Audio Devices: ");
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  ");
            sb2.append(m42736b(audioDeviceInfo.getType()));
            sb2.append(audioDeviceInfo.isSource() ? "(in): " : "(out): ");
            if (audioDeviceInfo.getChannelCounts().length > 0) {
                sb2.append("channels=");
                sb2.append(Arrays.toString(audioDeviceInfo.getChannelCounts()));
                sb2.append(", ");
            }
            if (audioDeviceInfo.getEncodings().length > 0) {
                sb2.append("encodings=");
                sb2.append(Arrays.toString(audioDeviceInfo.getEncodings()));
                sb2.append(", ");
            }
            if (audioDeviceInfo.getSampleRates().length > 0) {
                sb2.append("sample rates=");
                sb2.append(Arrays.toString(audioDeviceInfo.getSampleRates()));
                sb2.append(", ");
            }
            sb2.append("id=");
            sb2.append(audioDeviceInfo.getId());
            Logging.m39180b(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m42744j(String str) {
        m42747m(str);
        AudioManager audioManager = (AudioManager) C9810a.m39210a().getSystemService("audio");
        m42745k(str, audioManager);
        m42746l(str, audioManager);
        m42743i(str, audioManager);
    }

    /* JADX INFO: renamed from: k */
    public static void m42745k(String str, AudioManager audioManager) {
        Logging.m39180b(str, "Audio State: audio mode: " + m42749o(audioManager.getMode()) + ", has mic: " + m42741g() + ", mic muted: " + audioManager.isMicrophoneMute() + ", music active: " + audioManager.isMusicActive() + ", speakerphone: " + audioManager.isSpeakerphoneOn() + ", BT SCO: " + audioManager.isBluetoothScoOn());
    }

    /* JADX INFO: renamed from: l */
    public static void m42746l(String str, AudioManager audioManager) {
        int[] iArr = {0, 3, 2, 4, 5, 1};
        Logging.m39180b(str, "Audio State: ");
        boolean zIsVolumeFixed = audioManager.isVolumeFixed();
        Logging.m39180b(str, "  fixed volume=" + zIsVolumeFixed);
        if (zIsVolumeFixed) {
            return;
        }
        for (int i10 = 0; i10 < 6; i10++) {
            int i11 = iArr[i10];
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  " + m42751q(i11) + ": ");
            sb2.append("volume=");
            sb2.append(audioManager.getStreamVolume(i11));
            sb2.append(", max=");
            sb2.append(audioManager.getStreamMaxVolume(i11));
            m42748n(str, audioManager, i11, sb2);
            Logging.m39180b(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m42747m(String str) {
        Logging.m39180b(str, "Android SDK: " + Build.VERSION.SDK_INT + ", Release: " + Build.VERSION.RELEASE + ", Brand: " + Build.BRAND + ", Device: " + Build.DEVICE + ", Id: " + Build.ID + ", Hardware: " + Build.HARDWARE + ", Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", Product: " + Build.PRODUCT);
    }

    /* JADX INFO: renamed from: n */
    public static void m42748n(String str, AudioManager audioManager, int i10, StringBuilder sb2) {
        sb2.append(", muted=");
        sb2.append(audioManager.isStreamMute(i10));
    }

    /* JADX INFO: renamed from: o */
    public static String m42749o(int i10) {
        if (i10 == 0) {
            return "MODE_NORMAL";
        }
        if (i10 == 1) {
            return "MODE_RINGTONE";
        }
        if (i10 != 2) {
            return i10 != 3 ? "MODE_INVALID" : "MODE_IN_COMMUNICATION";
        }
        return "MODE_IN_CALL";
    }

    /* JADX INFO: renamed from: p */
    public static boolean m42750p() {
        return Build.HARDWARE.equals("goldfish") && Build.BRAND.startsWith("generic_");
    }

    /* JADX INFO: renamed from: q */
    public static String m42751q(int i10) {
        if (i10 == 0) {
            return "STREAM_VOICE_CALL";
        }
        if (i10 == 1) {
            return "STREAM_SYSTEM";
        }
        if (i10 == 2) {
            return "STREAM_RING";
        }
        if (i10 == 3) {
            return "STREAM_MUSIC";
        }
        if (i10 != 4) {
            return i10 != 5 ? "STREAM_INVALID" : "STREAM_NOTIFICATION";
        }
        return "STREAM_ALARM";
    }

    /* JADX INFO: renamed from: r */
    public static synchronized boolean m42752r() {
        try {
            if (f40199f) {
                Logging.m39182d("WebRtcAudioUtils", "Overriding default behavior; now using WebRTC AEC!");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f40199f;
    }

    /* JADX INFO: renamed from: s */
    public static synchronized boolean m42753s() {
        try {
            if (f40200g) {
                Logging.m39182d("WebRtcAudioUtils", "Overriding default behavior; now using WebRTC NS!");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f40200g;
    }
}
