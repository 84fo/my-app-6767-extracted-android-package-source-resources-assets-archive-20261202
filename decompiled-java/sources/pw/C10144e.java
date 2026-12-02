package pw;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.webrtc.voiceengine.AbstractC9793a;
import p204j.ActivityC6690b;
import p402qw.C10558a;

/* JADX INFO: renamed from: pw.e */
/* JADX INFO: loaded from: classes2.dex */
public class C10144e extends AbstractC9793a {

    /* JADX INFO: renamed from: b */
    public final Context f38076b;

    /* JADX INFO: renamed from: c */
    public final AudioManager f38077c;

    /* JADX INFO: renamed from: d */
    public AbstractC9793a.a f38078d;

    /* JADX INFO: renamed from: e */
    public c f38079e;

    /* JADX INFO: renamed from: g */
    public boolean f38081g;

    /* JADX INFO: renamed from: h */
    public boolean f38082h;

    /* JADX INFO: renamed from: i */
    public boolean f38083i;

    /* JADX INFO: renamed from: k */
    public final b f38085k;

    /* JADX INFO: renamed from: l */
    public b f38086l;

    /* JADX INFO: renamed from: m */
    public final C10147h f38087m;

    /* JADX INFO: renamed from: o */
    public final BroadcastReceiver f38089o;

    /* JADX INFO: renamed from: p */
    public AudioManager.OnAudioFocusChangeListener f38090p;

    /* JADX INFO: renamed from: q */
    public AudioFocusRequest f38091q;

    /* JADX INFO: renamed from: f */
    public int f38080f = -2;

    /* JADX INFO: renamed from: j */
    public int f38084j = 0;

    /* JADX INFO: renamed from: n */
    public Set<b> f38088n = new HashSet();

    /* JADX INFO: renamed from: pw.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38092a;

        static {
            int[] iArr = new int[b.values().length];
            f38092a = iArr;
            try {
                iArr[b.SPEAKER_PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38092a[b.EARPIECE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38092a[b.WIRED_HEADSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38092a[b.BLUETOOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: pw.e$b */
    public enum b {
        SPEAKER_PHONE,
        WIRED_HEADSET,
        EARPIECE,
        BLUETOOTH,
        NONE
    }

    /* JADX INFO: renamed from: pw.e$c */
    public enum c {
        UNINITIALIZED,
        RUNNING
    }

    /* JADX INFO: renamed from: pw.e$d */
    public class d extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("state", 0);
            int intExtra2 = intent.getIntExtra("microphone", 0);
            String stringExtra = intent.getStringExtra("name");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("WiredHeadsetReceiver.onReceive");
            sb2.append(C10558a.m41800k());
            sb2.append(": a=");
            sb2.append(intent.getAction());
            sb2.append(", s=");
            sb2.append(intExtra == 0 ? "unplugged" : "plugged");
            sb2.append(", m=");
            sb2.append(intExtra2 == 1 ? "mic" : "no mic");
            sb2.append(", n=");
            sb2.append(stringExtra);
            sb2.append(", sb=");
            sb2.append(isInitialStickyBroadcast());
            Log.d("AppRtcAudioManager", sb2.toString());
            C10144e.this.f38083i = intExtra == 1;
            C10144e.this.m40437B();
        }

        public d() {
        }
    }

    public C10144e(Context context) {
        Log.d("AppRtcAudioManager", "ctor");
        C10558a.m41795f();
        this.f38076b = context;
        this.f38077c = (AudioManager) context.getSystemService("audio");
        this.f38087m = C10147h.m40460n(context, new C10147h.f() { // from class: pw.b
            @Override // pw.C10147h.f
            /* JADX INFO: renamed from: a */
            public final void mo40429a() {
                this.f38074a.m40437B();
            }
        });
        this.f38089o = new d();
        this.f38079e = c.UNINITIALIZED;
        b bVar = b.SPEAKER_PHONE;
        this.f38085k = bVar;
        Log.d("AppRtcAudioManager", "defaultAudioDevice: " + bVar);
        C10558a.m41810u("AppRtcAudioManager");
        m39195g(this);
    }

    /* JADX INFO: renamed from: p */
    public static C10144e m40435p(Context context) {
        return new C10144e(context);
    }

    /* JADX INFO: renamed from: A */
    public final void m40436A(BroadcastReceiver broadcastReceiver) {
        this.f38076b.unregisterReceiver(broadcastReceiver);
    }

    /* JADX INFO: renamed from: B */
    public final void m40437B() {
        b bVar;
        C10558a.m41795f();
        Log.d("AppRtcAudioManager", "---> updateAudioDeviceState: wired headset=" + this.f38083i + ", BT isHeadsetAvailable=" + this.f38087m.m40485s());
        Log.d("AppRtcAudioManager", "Device status: available=" + this.f38088n + ", selected=" + this.f38086l);
        AudioManager audioManager = this.f38077c;
        if (audioManager != null && audioManager.getMode() != 3) {
            Log.w("AppRtcAudioManager", "Mode != MODE_IN_COMMUNICATION");
            C10558a.m41812w("AppRtcAudioManager", this.f38077c, 3);
        }
        if (this.f38079e == c.UNINITIALIZED) {
            Log.d("AppRtcAudioManager", "updateAudioDeviceState: amState == AudioManagerState.UNINITIALIZED");
            return;
        }
        HashSet hashSet = new HashSet();
        if (this.f38087m.m40486t()) {
            hashSet.add(b.BLUETOOTH);
        }
        if (this.f38083i) {
            hashSet.add(b.WIRED_HEADSET);
        } else {
            hashSet.add(b.SPEAKER_PHONE);
            if (m40439q()) {
                hashSet.add(b.EARPIECE);
            }
        }
        boolean zEquals = this.f38088n.equals(hashSet);
        this.f38088n = hashSet;
        if (this.f38087m.m40486t()) {
            bVar = b.BLUETOOTH;
        } else {
            bVar = this.f38083i ? b.WIRED_HEADSET : this.f38085k;
        }
        if (bVar != this.f38086l || !zEquals) {
            m40444v(bVar);
            Log.d("AppRtcAudioManager", "New device status: available=" + this.f38088n + ", selected=" + bVar);
            if (this.f38078d != null) {
                HashSet hashSet2 = new HashSet();
                Iterator<b> it = this.f38088n.iterator();
                while (it.hasNext()) {
                    hashSet2.add(it.next().toString());
                }
                this.f38078d.mo39184a(this.f38086l.toString(), hashSet2);
            }
        }
        Log.d("AppRtcAudioManager", "<--- updateAudioDeviceState done");
    }

    @Override // org.webrtc.voiceengine.AbstractC9793a
    /* JADX INFO: renamed from: d */
    public void mo39192d() {
        if (this.f38079e != c.UNINITIALIZED) {
            mo39197i();
        }
    }

    @Override // org.webrtc.voiceengine.AbstractC9793a
    /* JADX INFO: renamed from: e */
    public void mo39193e(ActivityC6690b activityC6690b) {
    }

    @Override // org.webrtc.voiceengine.AbstractC9793a
    /* JADX INFO: renamed from: h */
    public void mo39196h(final AbstractC9793a.a aVar) {
        Log.d("AppRtcAudioManager", "startCommunication");
        this.f38084j++;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: pw.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f38072a.m40441s(aVar);
            }
        });
    }

    @Override // org.webrtc.voiceengine.AbstractC9793a
    /* JADX INFO: renamed from: i */
    public void mo39197i() {
        Log.d("AppRtcAudioManager", "stopCommunication");
        int i10 = this.f38084j - 1;
        this.f38084j = i10;
        if (i10 == 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: pw.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38075a.m40448z();
                }
            });
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m40438o() {
        AudioManager audioManager = this.f38077c;
        if (audioManager == null) {
            return;
        }
        audioManager.abandonAudioFocusRequest(this.f38091q);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m40439q() {
        return this.f38076b.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    /* JADX INFO: renamed from: r */
    public final boolean m40440r() {
        AudioManager audioManager = this.f38077c;
        if (audioManager == null) {
            return false;
        }
        for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(3)) {
            int type = audioDeviceInfo.getType();
            if (type == 3) {
                Log.d("AppRtcAudioManager", "hasWiredHeadset: found wired headset");
                return true;
            }
            if (type == 11) {
                Log.d("AppRtcAudioManager", "hasWiredHeadset: found USB audio device");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final void m40442t(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f38076b.registerReceiver(broadcastReceiver, intentFilter);
    }

    /* JADX INFO: renamed from: u */
    public final void m40443u() {
        if (this.f38077c == null) {
            return;
        }
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAcceptsDelayedFocusGain(true).setWillPauseWhenDucked(true).setOnAudioFocusChangeListener(this.f38090p).build();
        this.f38091q = audioFocusRequestBuild;
        Log.d("AppRtcAudioManager", "requestAudioFocusNew: result = " + C10558a.m41797h(this.f38077c.requestAudioFocus(audioFocusRequestBuild)));
    }

    /* JADX INFO: renamed from: v */
    public final void m40444v(b bVar) {
        Log.d("AppRtcAudioManager", "setAudioDeviceInternal(device=" + bVar + ")");
        C10558a.m41790a(this.f38088n.contains(bVar));
        int i10 = a.f38092a[bVar.ordinal()];
        if (i10 == 1) {
            m40446x(true);
        } else if (i10 == 2 || i10 == 3 || i10 == 4) {
            m40446x(false);
        } else {
            Log.e("AppRtcAudioManager", "Invalid audio device selection");
        }
        this.f38086l = bVar;
    }

    /* JADX INFO: renamed from: w */
    public final void m40445w(boolean z10) {
        AudioManager audioManager = this.f38077c;
        if (audioManager == null || audioManager.isMicrophoneMute() == z10) {
            return;
        }
        this.f38077c.setMicrophoneMute(z10);
    }

    /* JADX INFO: renamed from: x */
    public final void m40446x(boolean z10) {
        AudioManager audioManager = this.f38077c;
        if (audioManager == null || audioManager.isSpeakerphoneOn() == z10) {
            return;
        }
        this.f38077c.setSpeakerphoneOn(z10);
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void m40441s(AbstractC9793a.a aVar) {
        Log.d("AppRtcAudioManager", "start");
        C10558a.m41795f();
        if (this.f38077c == null) {
            Log.w("AppRtcAudioManager", "start: audioManager == null");
            return;
        }
        c cVar = this.f38079e;
        c cVar2 = c.RUNNING;
        if (cVar == cVar2) {
            Log.w("AppRtcAudioManager", "AudioManager is already active");
            return;
        }
        Log.d("AppRtcAudioManager", "AudioManager starts...");
        this.f38078d = aVar;
        this.f38079e = cVar2;
        this.f38080f = this.f38077c.getMode();
        this.f38081g = this.f38077c.isSpeakerphoneOn();
        this.f38082h = this.f38077c.isMicrophoneMute();
        this.f38083i = m40440r();
        this.f38090p = new AudioManager.OnAudioFocusChangeListener() { // from class: pw.d
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i10) {
                Log.d("AppRtcAudioManager", "onAudioFocusChange: " + C10558a.m41796g(i10));
            }
        };
        m40443u();
        C10558a.m41812w("AppRtcAudioManager", this.f38077c, 3);
        m40445w(false);
        this.f38086l = b.NONE;
        this.f38088n.clear();
        this.f38087m.m40465E();
        m40437B();
        m40442t(this.f38089o, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        Log.d("AppRtcAudioManager", "AudioManager started");
    }

    /* JADX INFO: renamed from: z */
    public void m40448z() {
        Log.d("AppRtcAudioManager", "stop");
        C10558a.m41795f();
        if (this.f38079e != c.RUNNING) {
            Log.w("AppRtcAudioManager", "Trying to stop AudioManager in incorrect state: " + this.f38079e);
            return;
        }
        this.f38079e = c.UNINITIALIZED;
        m40436A(this.f38089o);
        this.f38087m.m40469I();
        if (this.f38077c != null) {
            m40446x(this.f38081g);
            m40445w(this.f38082h);
            int i10 = this.f38080f;
            if (i10 != -2) {
                C10558a.m41812w("AppRtcAudioManager", this.f38077c, i10);
            }
            m40438o();
        }
        this.f38090p = null;
        Log.d("AppRtcAudioManager", "Abandoned audio focus for VOICE_CALL streams");
        this.f38078d = null;
        Log.d("AppRtcAudioManager", "AudioManager stopped");
    }
}
