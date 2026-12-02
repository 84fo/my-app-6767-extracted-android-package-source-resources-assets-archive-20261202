package org.webrtc.voiceengine;

import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.os.Build;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import org.webrtc.Logging;
import p351ow.C9810a;
import rw.C10848a;
import rw.C10850c;

/* JADX INFO: loaded from: classes2.dex */
public class WebRtcAudioManager {
    private static final int BITS_PER_SAMPLE = 16;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_FRAME_PER_BUFFER = 256;
    private static final String TAG = "WebRtcAudioManager";
    private static final boolean blacklistDeviceForAAudioUsage = true;
    private static boolean blacklistDeviceForOpenSLESUsage = false;
    private static boolean blacklistDeviceForOpenSLESUsageIsOverridden = false;
    private static boolean useAudioManagerCommunicationMode = true;
    private static boolean useStereoInput;
    private static boolean useStereoOutput;
    private boolean aAudio;
    private final AudioManager audioManager;
    private final C9791a audioManagerEvents;
    private boolean hardwareAEC;
    private boolean hardwareAGC;
    private boolean hardwareNS;
    private boolean initialized;
    private int inputBufferSize;
    private int inputChannels;
    private boolean lowLatencyInput;
    private boolean lowLatencyOutput;
    private final long nativeAudioManager;
    private int nativeChannels;
    private int nativeSampleRate;
    private int outputBufferSize;
    private int outputChannels;
    private boolean proAudio;
    private int sampleRate;
    private final C9792b volumeLogger;

    /* JADX INFO: renamed from: org.webrtc.voiceengine.WebRtcAudioManager$a */
    public class C9791a implements AbstractC9793a.a {
        @Override // org.webrtc.voiceengine.AbstractC9793a.a
        /* JADX INFO: renamed from: a */
        public void mo39184a(String str, Set<String> set) {
            Logging.m39180b(WebRtcAudioManager.TAG, "onAudioDeviceChanged: selectedAudioDevice: " + str);
            C10850c.m42744j(WebRtcAudioManager.TAG);
        }

        public C9791a() {
        }
    }

    /* JADX INFO: renamed from: org.webrtc.voiceengine.WebRtcAudioManager$b */
    public static class C9792b {

        /* JADX INFO: renamed from: a */
        public final AudioManager f36884a;

        /* JADX INFO: renamed from: b */
        public Timer f36885b;

        /* JADX INFO: renamed from: org.webrtc.voiceengine.WebRtcAudioManager$b$a */
        public class a extends TimerTask {

            /* JADX INFO: renamed from: a */
            public final int f36886a;

            /* JADX INFO: renamed from: b */
            public final int f36887b;

            public a(int i10, int i11) {
                this.f36886a = i10;
                this.f36887b = i11;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int mode = C9792b.this.f36884a.getMode();
                if (mode == 1) {
                    Logging.m39180b(WebRtcAudioManager.TAG, "STREAM_RING stream volume: " + C9792b.this.f36884a.getStreamVolume(2) + " (max=" + this.f36886a + ")");
                    return;
                }
                if (mode == 3) {
                    Logging.m39180b(WebRtcAudioManager.TAG, "VOICE_CALL stream volume: " + C9792b.this.f36884a.getStreamVolume(0) + " (max=" + this.f36887b + ")");
                }
            }
        }

        public C9792b(AudioManager audioManager) {
            this.f36884a = audioManager;
        }

        /* JADX INFO: renamed from: c */
        public void m39187c() {
            Timer timer = new Timer("WebRtcVolumeLevelLoggerThread");
            this.f36885b = timer;
            timer.schedule(new a(this.f36884a.getStreamMaxVolume(2), this.f36884a.getStreamMaxVolume(0)), 0L, 30000L);
        }

        /* JADX INFO: renamed from: d */
        public final void m39188d() {
            Timer timer = this.f36885b;
            if (timer != null) {
                timer.cancel();
                this.f36885b = null;
            }
        }
    }

    public WebRtcAudioManager(long j10) {
        Logging.m39180b(TAG, "ctor" + C10850c.m42740f());
        this.nativeAudioManager = j10;
        AudioManager audioManager = (AudioManager) C9810a.m39210a().getSystemService("audio");
        this.audioManager = audioManager;
        if (AbstractC9793a.m39190c()) {
            this.audioManagerEvents = new C9791a();
        } else {
            this.audioManagerEvents = null;
            if (useAudioManagerCommunicationMode) {
                audioManager.setMode(3);
            }
        }
        this.volumeLogger = new C9792b(audioManager);
        storeAudioParameters();
        nativeCacheAudioParameters(this.sampleRate, this.outputChannels, this.inputChannels, this.hardwareAEC, this.hardwareAGC, this.hardwareNS, this.lowLatencyOutput, this.lowLatencyInput, this.proAudio, this.aAudio, this.outputBufferSize, this.inputBufferSize, j10);
        C10850c.m42744j(TAG);
    }

    private static void assertTrue(boolean z10) {
        if (!z10) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private void dispose() {
        Logging.m39180b(TAG, "dispose" + C10850c.m42740f());
        if (this.initialized) {
            if (AbstractC9793a.m39190c()) {
                AbstractC9793a.m39189b().mo39197i();
            }
            this.volumeLogger.m39188d();
        }
    }

    private int getLowLatencyInputFramesPerBuffer() {
        assertTrue(isLowLatencyInputSupported());
        return getLowLatencyOutputFramesPerBuffer();
    }

    private int getLowLatencyOutputFramesPerBuffer() {
        assertTrue(isLowLatencyOutputSupported());
        String property = this.audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (property == null) {
            return 256;
        }
        return Integer.parseInt(property);
    }

    private static int getMinInputFrameSize(int i10, int i11) {
        return AudioRecord.getMinBufferSize(i10, i11 == 1 ? 16 : 12, 2) / (i11 * 2);
    }

    private static int getMinOutputFrameSize(int i10, int i11) {
        return AudioTrack.getMinBufferSize(i10, i11 == 1 ? 4 : 12, 2) / (i11 * 2);
    }

    private int getNativeOutputSampleRate() {
        if (C10850c.m42750p()) {
            Logging.m39180b(TAG, "Running emulator, overriding sample rate to 8 kHz.");
            return 8000;
        }
        if (C10850c.m42742h()) {
            Logging.m39180b(TAG, "Default sample rate is overriden to " + C10850c.m42739e() + " Hz");
            return C10850c.m42739e();
        }
        int sampleRateForApiLevel = getSampleRateForApiLevel();
        Logging.m39180b(TAG, "Sample rate is set to " + sampleRateForApiLevel + " Hz");
        return sampleRateForApiLevel;
    }

    private int getSampleRateForApiLevel() {
        String property = this.audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        return property == null ? C10850c.m42739e() : Integer.parseInt(property);
    }

    public static synchronized boolean getStereoInput() {
        return useStereoInput;
    }

    public static synchronized boolean getStereoOutput() {
        return useStereoOutput;
    }

    private boolean hasEarpiece() {
        return C9810a.m39210a().getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    private boolean init() {
        Logging.m39180b(TAG, "init" + C10850c.m42740f());
        if (this.initialized) {
            return blacklistDeviceForAAudioUsage;
        }
        Logging.m39180b(TAG, "audio mode is: " + C10850c.m42749o(this.audioManager.getMode()));
        this.initialized = blacklistDeviceForAAudioUsage;
        this.volumeLogger.m39187c();
        if (AbstractC9793a.m39190c()) {
            AbstractC9793a.m39189b().mo39196h(this.audioManagerEvents);
        }
        return blacklistDeviceForAAudioUsage;
    }

    private boolean isAAudioSupported() {
        Logging.m39182d(TAG, "AAudio support is currently disabled on all devices!");
        return false;
    }

    private static boolean isAcousticEchoCancelerSupported() {
        return C10848a.m42723a();
    }

    private boolean isCommunicationModeEnabled() {
        if (this.audioManager.getMode() == 3) {
            return blacklistDeviceForAAudioUsage;
        }
        return false;
    }

    private boolean isDeviceBlacklistedForOpenSLESUsage() {
        boolean zM42735a = blacklistDeviceForOpenSLESUsageIsOverridden ? blacklistDeviceForOpenSLESUsage : C10850c.m42735a();
        if (zM42735a) {
            Logging.m39180b(TAG, Build.MODEL + " is blacklisted for OpenSL ES usage!");
        }
        return zM42735a;
    }

    private boolean isLowLatencyOutputSupported() {
        return C9810a.m39210a().getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    private static boolean isNoiseSuppressorSupported() {
        return C10848a.m42724b();
    }

    private boolean isProAudioSupported() {
        if (C9810a.m39210a().getPackageManager().hasSystemFeature("android.hardware.audio.pro")) {
            return blacklistDeviceForAAudioUsage;
        }
        return false;
    }

    private native void nativeCacheAudioParameters(int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i13, int i14, long j10);

    public static synchronized void setBlacklistDeviceForOpenSLESUsage(boolean z10) {
        blacklistDeviceForOpenSLESUsageIsOverridden = blacklistDeviceForAAudioUsage;
        blacklistDeviceForOpenSLESUsage = z10;
    }

    private void setMicrophoneMute(boolean z10) {
        Logging.m39180b(TAG, "setMicrophoneMute(" + z10 + ")" + C10850c.m42740f());
        if (AbstractC9793a.m39190c()) {
            AbstractC9793a.m39189b().m39194f(z10);
        }
    }

    public static synchronized void setStereoInput(boolean z10) {
        Logging.m39182d(TAG, "Overriding default input behavior: setStereoInput(" + z10 + ')');
        useStereoInput = z10;
    }

    public static synchronized void setStereoOutput(boolean z10) {
        Logging.m39182d(TAG, "Overriding default output behavior: setStereoOutput(" + z10 + ')');
        useStereoOutput = z10;
    }

    public static void setUseAudioManagerCommunicationMode(boolean z10) {
        useAudioManagerCommunicationMode = z10;
    }

    private void storeAudioParameters() {
        this.outputChannels = getStereoOutput() ? 2 : 1;
        this.inputChannels = getStereoInput() ? 2 : 1;
        this.sampleRate = getNativeOutputSampleRate();
        this.hardwareAEC = isAcousticEchoCancelerSupported();
        this.hardwareAGC = false;
        this.hardwareNS = isNoiseSuppressorSupported();
        this.lowLatencyOutput = isLowLatencyOutputSupported();
        this.lowLatencyInput = isLowLatencyInputSupported();
        this.proAudio = isProAudioSupported();
        this.aAudio = isAAudioSupported();
        this.outputBufferSize = this.lowLatencyOutput ? getLowLatencyOutputFramesPerBuffer() : getMinOutputFrameSize(this.sampleRate, this.outputChannels);
        this.inputBufferSize = this.lowLatencyInput ? getLowLatencyInputFramesPerBuffer() : getMinInputFrameSize(this.sampleRate, this.inputChannels);
    }

    public boolean isLowLatencyInputSupported() {
        return isLowLatencyOutputSupported();
    }
}
