package pw;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import p402qw.C10558a;

/* JADX INFO: renamed from: pw.h */
/* JADX INFO: loaded from: classes2.dex */
public class C10147h {

    /* JADX INFO: renamed from: a */
    public final Context f38104a;

    /* JADX INFO: renamed from: b */
    public final f f38105b;

    /* JADX INFO: renamed from: c */
    public final AudioManager f38106c;

    /* JADX INFO: renamed from: d */
    public final Handler f38107d;

    /* JADX INFO: renamed from: e */
    public int f38108e;

    /* JADX INFO: renamed from: f */
    public e f38109f;

    /* JADX INFO: renamed from: g */
    public final BluetoothProfile.ServiceListener f38110g;

    /* JADX INFO: renamed from: h */
    public BluetoothAdapter f38111h;

    /* JADX INFO: renamed from: i */
    public BluetoothHeadset f38112i;

    /* JADX INFO: renamed from: j */
    public BluetoothDevice f38113j;

    /* JADX INFO: renamed from: k */
    public final BroadcastReceiver f38114k;

    /* JADX INFO: renamed from: l */
    public AudioDeviceCallback f38115l;

    /* JADX INFO: renamed from: m */
    public final Runnable f38116m = new Runnable() { // from class: pw.g
        @Override // java.lang.Runnable
        public final void run() {
            this.f38103a.m40477j();
        }
    };

    /* JADX INFO: renamed from: pw.h$a */
    public class a extends AudioDeviceCallback {
        public a() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            Log.d("AppRtcBluetoothMgr", "onAudioDevicesAdded");
            if (C10558a.m41802m(audioDeviceInfoArr, true)) {
                C10147h.this.m40491y();
            }
            if (C10558a.m41802m(audioDeviceInfoArr, false) && C10147h.this.f38109f == e.SCO_CONNECTED) {
                Log.d("AppRtcBluetoothMgr", "SCO_CONNECTED state but device in A2DP. Reconnecting...");
                C10147h.this.f38109f = e.HEADSET_AVAILABLE;
                C10147h.this.m40491y();
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            Log.d("AppRtcBluetoothMgr", "onAudioDevicesRemoved");
            if (C10558a.m41802m(audioDeviceInfoArr, true)) {
                C10147h.this.m40492z();
            }
        }
    }

    /* JADX INFO: renamed from: pw.h$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38118a;

        static {
            int[] iArr = new int[e.values().length];
            f38118a = iArr;
            try {
                iArr[e.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38118a[e.SCO_CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38118a[e.SCO_DISCONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38118a[e.HEADSET_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38118a[e.HEADSET_AVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38118a[e.SCO_CONNECTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: pw.h$c */
    public class c extends BroadcastReceiver {
        /* JADX INFO: renamed from: a */
        public void m40493a(@NonNull Intent intent) {
            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 10);
            Log.d("AppRtcBluetoothMgr", "BluetoothHeadsetBroadcastReceiver.onAudioStateChanged: a=ACTION_AUDIO_STATE_CHANGED, s=" + C10558a.m41793d(intExtra) + ", sb=" + isInitialStickyBroadcast() + ", BT state: " + C10147h.this.f38109f);
            switch (intExtra) {
                case 10:
                    Log.d("AppRtcBluetoothMgr", "+++ Bluetooth audio SCO is now disconnected");
                    if (!isInitialStickyBroadcast()) {
                        C10147h.this.m40490x();
                    } else {
                        Log.d("AppRtcBluetoothMgr", "Ignore STATE_AUDIO_DISCONNECTED initial sticky broadcast.");
                    }
                    break;
                case 11:
                    Log.d("AppRtcBluetoothMgr", "+++ Bluetooth audio SCO is now connecting...");
                    break;
                case 12:
                    C10147h.this.m40489w();
                    break;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m40494b(@NonNull Intent intent) {
            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
            Log.d("AppRtcBluetoothMgr", "BluetoothHeadsetBroadcastReceiver.onConnectionStateChanged: a=ACTION_CONNECTION_STATE_CHANGED, s=" + C10558a.m41794e(intExtra) + ", sb=" + isInitialStickyBroadcast() + ", BT state: " + C10147h.this.f38109f);
            if (intExtra == 0) {
                C10147h.this.m40492z();
            } else {
                if (intExtra != 2) {
                    return;
                }
                C10147h.this.m40491y();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m40495c(Intent intent) {
            int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
            Log.d("AppRtcBluetoothMgr", "BluetoothHeadsetBroadcastReceiver.onScoAudioStateUpdate: action=" + intent.getAction() + ", EXTRA_SCO_AUDIO_STATE=" + C10558a.m41792c(intExtra) + ", EXTRA_SCO_AUDIO_PREVIOUS_STATE=" + C10558a.m41792c(intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", 0)) + ", sb=" + isInitialStickyBroadcast() + ", bluetoothState= " + C10147h.this.f38109f);
            if (intExtra != 0) {
                if (intExtra != 1) {
                    return;
                }
                C10147h.this.m40489w();
            } else {
                if (isInitialStickyBroadcast()) {
                    return;
                }
                C10147h.this.m40490x();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C10147h.this.f38109f == e.UNINITIALIZED) {
                return;
            }
            String action = intent.getAction();
            Log.d("AppRtcBluetoothMgr", ">>> BluetoothHeadsetBroadcastReceiver.onReceive: action=" + action);
            if (intent.getExtras() != null) {
                Log.d("AppRtcBluetoothMgr", ">>> BluetoothHeadsetBroadcastReceiver.onReceive: extras=" + intent.getExtras().toString());
            }
            action.getClass();
            switch (action) {
                case "android.media.ACTION_SCO_AUDIO_STATE_UPDATED":
                    m40495c(intent);
                    break;
                case "android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED":
                    m40493a(intent);
                    break;
                case "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED":
                    m40494b(intent);
                    break;
            }
            Log.d("AppRtcBluetoothMgr", "<<< BluetoothHeadsetBroadcastReceiver.onReceive done: BT state=" + C10147h.this.f38109f);
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: pw.h$d */
    public class d implements BluetoothProfile.ServiceListener {
        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i10, BluetoothProfile bluetoothProfile) {
            if (i10 != 1 || C10147h.this.f38109f == e.UNINITIALIZED) {
                return;
            }
            Log.d("AppRtcBluetoothMgr", "BluetoothServiceListener.onServiceConnected: BT state=" + C10147h.this.f38109f);
            C10147h.this.m40461A((BluetoothHeadset) bluetoothProfile);
            Log.d("AppRtcBluetoothMgr", "onServiceConnected done: BT state=" + C10147h.this.f38109f);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i10) {
            if (i10 != 1 || C10147h.this.f38109f == e.UNINITIALIZED) {
                return;
            }
            Log.d("AppRtcBluetoothMgr", "BluetoothServiceListener.onServiceDisconnected: BT state=" + C10147h.this.f38109f);
            C10147h.this.m40462B();
            Log.d("AppRtcBluetoothMgr", "onServiceDisconnected done: BT state=" + C10147h.this.f38109f);
        }

        public d() {
        }
    }

    /* JADX INFO: renamed from: pw.h$e */
    public enum e {
        UNINITIALIZED,
        HEADSET_UNAVAILABLE,
        HEADSET_AVAILABLE,
        SCO_DISCONNECTING,
        SCO_CONNECTING,
        SCO_CONNECTED
    }

    /* JADX INFO: renamed from: pw.h$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo40429a();
    }

    public C10147h(Context context, f fVar) {
        Log.d("AppRtcBluetoothMgr", "ctor");
        C10558a.m41795f();
        this.f38104a = context;
        this.f38105b = fVar;
        this.f38106c = m40481o(context);
        this.f38109f = e.UNINITIALIZED;
        this.f38110g = new d();
        this.f38114k = new c();
        this.f38107d = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: n */
    public static C10147h m40460n(Context context, f fVar) {
        Log.d("AppRtcBluetoothMgr", "create" + C10558a.m41800k());
        return new C10147h(context, fVar);
    }

    /* JADX INFO: renamed from: A */
    public final void m40461A(BluetoothHeadset bluetoothHeadset) {
        Log.d("AppRtcBluetoothMgr", "onHeadsetProfileConnected");
        this.f38112i = bluetoothHeadset;
        m40474N();
    }

    /* JADX INFO: renamed from: B */
    public final void m40462B() {
        Log.d("AppRtcBluetoothMgr", "onHeadsetProfileDisconnected");
        m40471K();
        this.f38112i = null;
        this.f38113j = null;
        m40474N();
    }

    /* JADX INFO: renamed from: C */
    public final void m40463C() {
        Log.d("AppRtcBluetoothMgr", "registerAudioDeviceCallback");
        if (this.f38115l != null || this.f38106c == null) {
            return;
        }
        a aVar = new a();
        this.f38115l = aVar;
        this.f38106c.registerAudioDeviceCallback(aVar, this.f38107d);
    }

    /* JADX INFO: renamed from: D */
    public Intent m40464D(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return this.f38104a.registerReceiver(broadcastReceiver, intentFilter);
    }

    /* JADX INFO: renamed from: E */
    public void m40465E() {
        C10558a.m41795f();
        Log.d("AppRtcBluetoothMgr", "start");
        Log.d("AppRtcBluetoothMgr", "Starting AppRtcBluetoothManager...");
        AudioManager audioManager = this.f38106c;
        if (audioManager == null) {
            Log.w("AppRtcBluetoothMgr", "audioManager == null");
            return;
        }
        if (this.f38109f != e.UNINITIALIZED) {
            Log.w("AppRtcBluetoothMgr", "Invalid BT state");
            return;
        }
        this.f38112i = null;
        this.f38113j = null;
        this.f38108e = 0;
        if (!audioManager.isBluetoothScoAvailableOffCall()) {
            Log.e("AppRtcBluetoothMgr", "Bluetooth SCO audio is not available off call");
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.f38111h = defaultAdapter;
        if (defaultAdapter == null) {
            Log.w("AppRtcBluetoothMgr", "Device does not support Bluetooth");
            return;
        }
        if (!m40482p(this.f38104a, this.f38110g)) {
            Log.e("AppRtcBluetoothMgr", "BluetoothAdapter.getBluetoothHeadsetProfileProxy failed");
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        Intent intentM40464D = m40464D(this.f38114k, intentFilter);
        if (intentM40464D != null) {
            Log.d("AppRtcBluetoothMgr", "start: bluetoothHeadsetReceiver registered. receiverIntent.action=" + intentM40464D.getAction() + " receiverIntent.extras=" + intentM40464D.getExtras());
        }
        Log.d("AppRtcBluetoothMgr", "Bluetooth proxy for headset profile has started.");
        if (!m40478k()) {
            m40463C();
        }
        m40480m(e.HEADSET_UNAVAILABLE);
        Log.d("AppRtcBluetoothMgr", "start done: BT state=" + this.f38109f);
    }

    /* JADX INFO: renamed from: F */
    public final void m40466F() {
        AudioManager audioManager = this.f38106c;
        if (audioManager == null) {
            return;
        }
        audioManager.startBluetoothSco();
        this.f38106c.setBluetoothScoOn(true);
    }

    /* JADX INFO: renamed from: G */
    public final boolean m40467G() {
        C10558a.m41795f();
        if (this.f38106c == null) {
            Log.w("AppRtcBluetoothMgr", "startScoAudio: audioManager == null");
            return false;
        }
        Log.d("AppRtcBluetoothMgr", "startSco: BT state=" + this.f38109f + ", attempts: " + this.f38108e + ", SCO is on: " + m40487u());
        if (this.f38108e >= 2) {
            Log.e("AppRtcBluetoothMgr", "BT SCO connection fails - no more attempts");
            return false;
        }
        Log.d("AppRtcBluetoothMgr", "Starting Bluetooth SCO and waits for ACTION_AUDIO_STATE_CHANGED...");
        m40466F();
        this.f38108e++;
        m40468H();
        Log.d("AppRtcBluetoothMgr", "startScoAudio done: BT state=" + this.f38109f + ", SCO is on: " + m40487u());
        return true;
    }

    /* JADX INFO: renamed from: H */
    public final void m40468H() {
        C10558a.m41795f();
        Log.d("AppRtcBluetoothMgr", "startTimer");
        this.f38107d.removeCallbacks(this.f38116m);
        this.f38107d.postDelayed(this.f38116m, 4000L);
    }

    /* JADX INFO: renamed from: I */
    public void m40469I() {
        C10558a.m41795f();
        Log.d("AppRtcBluetoothMgr", "stop: BT state=" + this.f38109f);
        if (this.f38111h == null) {
            return;
        }
        e eVar = this.f38109f;
        e eVar2 = e.UNINITIALIZED;
        if (eVar == eVar2) {
            return;
        }
        m40472L();
        m40471K();
        m40473M(this.f38114k);
        m40479l();
        BluetoothHeadset bluetoothHeadset = this.f38112i;
        if (bluetoothHeadset != null) {
            this.f38111h.closeProfileProxy(1, bluetoothHeadset);
            this.f38112i = null;
        }
        this.f38111h = null;
        this.f38113j = null;
        m40480m(eVar2);
        Log.d("AppRtcBluetoothMgr", "stop done: BT state=" + this.f38109f);
    }

    /* JADX INFO: renamed from: J */
    public final void m40470J() {
        AudioManager audioManager = this.f38106c;
        if (audioManager == null) {
            return;
        }
        audioManager.stopBluetoothSco();
        this.f38106c.setBluetoothScoOn(false);
    }

    /* JADX INFO: renamed from: K */
    public final void m40471K() {
        C10558a.m41795f();
        if (this.f38106c == null) {
            Log.w("AppRtcBluetoothMgr", "stopScoAudio: audioManager == null");
            return;
        }
        Log.d("AppRtcBluetoothMgr", "stopScoAudio: BT state=" + this.f38109f + ", SCO is on: " + m40487u());
        e eVar = this.f38109f;
        if (eVar == e.SCO_CONNECTING || eVar == e.SCO_CONNECTED) {
            m40479l();
            m40470J();
            m40480m(e.SCO_DISCONNECTING);
            Log.d("AppRtcBluetoothMgr", "stopScoAudio done: BT state=" + this.f38109f + ", SCO is on: " + m40487u());
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m40472L() {
        AudioManager audioManager;
        Log.d("AppRtcBluetoothMgr", "unregisterAudioDeviceCallback");
        AudioDeviceCallback audioDeviceCallback = this.f38115l;
        if (audioDeviceCallback == null || (audioManager = this.f38106c) == null) {
            return;
        }
        audioManager.unregisterAudioDeviceCallback(audioDeviceCallback);
    }

    /* JADX INFO: renamed from: M */
    public void m40473M(BroadcastReceiver broadcastReceiver) {
        this.f38104a.unregisterReceiver(broadcastReceiver);
    }

    /* JADX INFO: renamed from: N */
    public final synchronized void m40474N() {
        try {
            Log.d("AppRtcBluetoothMgr", "update: bluetoothState=" + this.f38109f);
            e eVar = this.f38109f;
            int i10 = b.f38118a[eVar.ordinal()];
            if (i10 == 3 || i10 == 4 || i10 == 5) {
                eVar = m40476P() ? e.HEADSET_AVAILABLE : e.HEADSET_UNAVAILABLE;
            } else if (i10 == 6 && m40484r()) {
                eVar = e.SCO_CONNECTED;
            }
            if (eVar == e.HEADSET_AVAILABLE && this.f38108e < 2) {
                Log.d("AppRtcBluetoothMgr", "Starting SCO Audio...");
                if (m40467G()) {
                    eVar = e.SCO_CONNECTING;
                }
            }
            if (eVar != this.f38109f) {
                m40480m(eVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m40475O() {
        C10558a.m41795f();
        Log.d("AppRtcBluetoothMgr", "updateAudioDeviceState");
        m40488v();
        f fVar = this.f38105b;
        if (fVar != null) {
            fVar.mo40429a();
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m40476P() {
        boolean zM41801l = false;
        if (this.f38109f == e.UNINITIALIZED) {
            Log.d("AppRtcBluetoothMgr", "updateDevice: not initialized!");
            return false;
        }
        if (this.f38112i == null) {
            Log.d("AppRtcBluetoothMgr", "updateDevice: bluetoothHeadset is null. bluetoothState=" + this.f38109f);
            return false;
        }
        if (m40478k()) {
            BluetoothDevice bluetoothDeviceM41799j = C10558a.m41799j("AppRtcBluetoothMgr", this.f38104a, this.f38112i);
            this.f38113j = bluetoothDeviceM41799j;
            if (bluetoothDeviceM41799j == null) {
                Log.d("AppRtcBluetoothMgr", "updateDevice: No connected bluetooth headset");
            } else {
                C10558a.m41809t("AppRtcBluetoothMgr", this.f38104a, this.f38112i, bluetoothDeviceM41799j);
                zM41801l = true;
            }
        } else {
            AudioManager audioManager = this.f38106c;
            if (audioManager != null) {
                C10558a.m41807r("AppRtcBluetoothMgr", audioManager);
                zM41801l = C10558a.m41801l(this.f38106c, false);
                Log.d("AppRtcBluetoothMgr", "updateDevice: permission not granted, bluetoothState=" + this.f38109f);
            }
        }
        Log.d("AppRtcBluetoothMgr", "updateDevice done: hasBluetoothHeadset=" + zM41801l);
        return zM41801l;
    }

    /* JADX INFO: renamed from: j */
    public final void m40477j() {
        boolean zM40484r;
        C10558a.m41795f();
        if (this.f38109f == e.UNINITIALIZED || this.f38112i == null) {
            Log.d("AppRtcBluetoothMgr", "bluetoothTimeout: not initialized! BT state=" + this.f38109f);
            return;
        }
        Log.d("AppRtcBluetoothMgr", "bluetoothTimeout: BT state=" + this.f38109f + ", attempts: " + this.f38108e + ", SCO is on: " + m40487u());
        if (this.f38109f != e.SCO_CONNECTING) {
            return;
        }
        if (m40478k()) {
            BluetoothDevice bluetoothDeviceM41798i = C10558a.m41798i("AppRtcBluetoothMgr", this.f38104a, this.f38112i);
            this.f38113j = bluetoothDeviceM41798i;
            zM40484r = bluetoothDeviceM41798i != null;
        } else {
            zM40484r = m40484r();
        }
        if (zM40484r) {
            m40489w();
        } else {
            Log.w("AppRtcBluetoothMgr", "BT failed to connect after timeout");
            m40471K();
        }
        Log.d("AppRtcBluetoothMgr", "bluetoothTimeout done: BT state=" + this.f38109f);
    }

    /* JADX INFO: renamed from: k */
    public boolean m40478k() {
        return Build.VERSION.SDK_INT < 31;
    }

    /* JADX INFO: renamed from: l */
    public final void m40479l() {
        C10558a.m41795f();
        Log.d("AppRtcBluetoothMgr", "cancelTimer");
        this.f38107d.removeCallbacks(this.f38116m);
    }

    /* JADX INFO: renamed from: m */
    public final void m40480m(e eVar) {
        if (eVar != this.f38109f) {
            Log.d("AppRtcBluetoothMgr", "Changing state from " + this.f38109f + " to " + eVar);
            this.f38109f = eVar;
            if (eVar != e.UNINITIALIZED) {
                m40475O();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public AudioManager m40481o(Context context) {
        return (AudioManager) context.getSystemService("audio");
    }

    /* JADX INFO: renamed from: p */
    public boolean m40482p(Context context, BluetoothProfile.ServiceListener serviceListener) {
        BluetoothAdapter bluetoothAdapter = this.f38111h;
        if (bluetoothAdapter == null) {
            return false;
        }
        return bluetoothAdapter.getProfileProxy(context, serviceListener, 1);
    }

    /* JADX INFO: renamed from: q */
    public final e m40483q() {
        C10558a.m41795f();
        return this.f38109f;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m40484r() {
        if (m40478k()) {
            return C10558a.m41804o("AppRtcBluetoothMgr", this.f38104a, this.f38112i, this.f38113j);
        }
        AudioManager audioManager = this.f38106c;
        if (audioManager != null) {
            return C10558a.m41801l(audioManager, true);
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public boolean m40485s() {
        return m40483q() == e.SCO_CONNECTED || m40483q() == e.SCO_CONNECTING || m40483q() == e.HEADSET_AVAILABLE;
    }

    /* JADX INFO: renamed from: t */
    public boolean m40486t() {
        return m40483q() == e.SCO_CONNECTED;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m40487u() {
        AudioManager audioManager = this.f38106c;
        if (audioManager == null) {
            return false;
        }
        return audioManager.isBluetoothScoOn();
    }

    /* JADX INFO: renamed from: v */
    public final void m40488v() {
        Log.d("AppRtcBluetoothMgr", "bluetoothState=" + this.f38109f);
        AudioManager audioManager = this.f38106c;
        if (audioManager != null) {
            C10558a.m41807r("AppRtcBluetoothMgr", audioManager);
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            BluetoothAdapter bluetoothAdapter = this.f38111h;
            if (bluetoothAdapter != null && defaultAdapter != bluetoothAdapter) {
                Log.d("AppRtcBluetoothMgr", "Cached adapter different that default BluetoothAdapter!");
            }
        } else {
            Log.d("AppRtcBluetoothMgr", "Default BluetoothAdapter unavailable!");
        }
        if (Build.VERSION.SDK_INT >= 31 && !C10558a.m41803n(this.f38104a, "android.permission.BLUETOOTH_CONNECT")) {
            Log.d("AppRtcBluetoothMgr", "logBluetoothStatus: BLUETOOTH_CONNECT not granted!");
            return;
        }
        BluetoothHeadset bluetoothHeadset = this.f38112i;
        if (bluetoothHeadset != null) {
            C10558a.m41808s("AppRtcBluetoothMgr", this.f38104a, bluetoothHeadset);
        } else {
            Log.d("AppRtcBluetoothMgr", "No headset connected.");
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m40489w() {
        Log.d("AppRtcBluetoothMgr", "onHeadsetAudioConnected");
        if (this.f38109f == e.SCO_CONNECTED) {
            Log.d("AppRtcBluetoothMgr", "onHeadsetAudioConnected: Audio already connected. state=" + this.f38109f);
            return;
        }
        m40479l();
        if (this.f38109f != e.SCO_CONNECTING) {
            Log.w("AppRtcBluetoothMgr", "Unexpected state BluetoothHeadset.STATE_AUDIO_CONNECTED");
            return;
        }
        Log.d("AppRtcBluetoothMgr", "+++ Bluetooth audio SCO is now connected");
        this.f38108e = 0;
        m40474N();
    }

    /* JADX INFO: renamed from: x */
    public final void m40490x() {
        Log.d("AppRtcBluetoothMgr", "onHeadsetAudioDisconnected");
        m40480m(e.HEADSET_AVAILABLE);
        this.f38108e = 0;
        m40474N();
    }

    /* JADX INFO: renamed from: y */
    public final void m40491y() {
        Log.d("AppRtcBluetoothMgr", "onHeadsetConnected");
        this.f38108e = 0;
        m40474N();
    }

    /* JADX INFO: renamed from: z */
    public final void m40492z() {
        Log.d("AppRtcBluetoothMgr", "onHeadsetDisconnected");
        m40471K();
        m40474N();
    }
}
