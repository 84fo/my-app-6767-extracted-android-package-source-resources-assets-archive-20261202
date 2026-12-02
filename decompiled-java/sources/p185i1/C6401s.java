package p185i1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Build;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p144g0.C5555r1;
import p206j1.C6712a;
import p206j1.C6713b;
import p206j1.C6715d;
import p206j1.C6716e;
import p234k1.C6944c;
import p549x2.C12778g;

/* JADX INFO: renamed from: i1.s */
/* JADX INFO: loaded from: classes.dex */
public class C6401s implements InterfaceC6398p {

    /* JADX INFO: renamed from: m */
    public static final long f24786m = TimeUnit.MILLISECONDS.toNanos(500);

    /* JADX INFO: renamed from: a */
    public AudioRecord f24787a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6378a f24788b;

    /* JADX INFO: renamed from: f */
    public final int f24792f;

    /* JADX INFO: renamed from: g */
    public final int f24793g;

    /* JADX INFO: renamed from: h */
    public InterfaceC6398p.a f24794h;

    /* JADX INFO: renamed from: i */
    public Executor f24795i;

    /* JADX INFO: renamed from: j */
    public long f24796j;

    /* JADX INFO: renamed from: k */
    public AudioManager.AudioRecordingCallback f24797k;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f24789c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f24790d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public final AtomicReference<Boolean> f24791e = new AtomicReference<>(null);

    /* JADX INFO: renamed from: l */
    public boolean f24798l = false;

    /* JADX INFO: renamed from: i1.s$a */
    public class a extends AudioManager.AudioRecordingCallback {
        public a() {
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            for (AudioRecordingConfiguration audioRecordingConfiguration : list) {
                if (C6713b.m28549a(audioRecordingConfiguration) == C6401s.this.f24787a.getAudioSessionId()) {
                    C6401s.this.m27486o(C6715d.m28553b(audioRecordingConfiguration));
                    return;
                }
            }
        }
    }

    public C6401s(AbstractC6378a abstractC6378a, Context context) throws InterfaceC6398p.b {
        if (!m27482n(abstractC6378a.mo27398e(), abstractC6378a.mo27399f(), abstractC6378a.mo27395b())) {
            throw new UnsupportedOperationException(String.format("The combination of sample rate %d, channel count %d and audio format %d is not supported.", Integer.valueOf(abstractC6378a.mo27398e()), Integer.valueOf(abstractC6378a.mo27399f()), Integer.valueOf(abstractC6378a.mo27395b())));
        }
        this.f24788b = abstractC6378a;
        this.f24793g = abstractC6378a.m27397d();
        int iM27480l = m27480l(abstractC6378a.mo27398e(), abstractC6378a.mo27399f(), abstractC6378a.mo27395b());
        C12778g.m48589i(iM27480l > 0);
        int i10 = iM27480l * 2;
        this.f24792f = i10;
        AudioRecord audioRecordM27479j = m27479j(i10, abstractC6378a, context);
        this.f24787a = audioRecordM27479j;
        m27476e(audioRecordM27479j);
    }

    /* JADX INFO: renamed from: e */
    public static void m27476e(AudioRecord audioRecord) throws InterfaceC6398p.b {
        if (audioRecord.getState() == 1) {
            return;
        }
        audioRecord.release();
        throw new InterfaceC6398p.b("Unable to initialize AudioRecord");
    }

    /* JADX INFO: renamed from: h */
    public static AudioFormat m27477h(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(C6402t.m27488b(i11)).setEncoding(i12).build();
    }

    /* JADX INFO: renamed from: i */
    public static AudioFormat m27478i(AbstractC6378a abstractC6378a) {
        return m27477h(abstractC6378a.mo27398e(), abstractC6378a.mo27399f(), abstractC6378a.mo27395b());
    }

    /* JADX INFO: renamed from: j */
    public static AudioRecord m27479j(int i10, AbstractC6378a abstractC6378a, Context context) {
        int i11 = Build.VERSION.SDK_INT;
        AudioFormat audioFormatM27478i = m27478i(abstractC6378a);
        AudioRecord.Builder builderM28545b = C6712a.m28545b();
        if (i11 >= 31 && context != null) {
            C6716e.m28556a(builderM28545b, context);
        }
        C6712a.m28547d(builderM28545b, abstractC6378a.mo27396c());
        C6712a.m28546c(builderM28545b, audioFormatM27478i);
        C6712a.m28548e(builderM28545b, i10);
        try {
            return C6712a.m28544a(builderM28545b);
        } catch (UnsupportedOperationException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m27480l(int i10, int i11, int i12) {
        return AudioRecord.getMinBufferSize(i10, C6402t.m27487a(i11), i12);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m27481m() {
        return C6944c.m29107b(AudioTimestampFramePositionIncorrectQuirk.class) != null;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m27482n(int i10, int i11, int i12) {
        if (i10 <= 0 || i11 <= 0 || m27480l(i10, i11, i12) <= 0) {
            return false;
        }
        try {
            m27477h(i10, i11, i12);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // p185i1.InterfaceC6398p
    /* JADX INFO: renamed from: a */
    public void mo27416a() {
        AudioManager.AudioRecordingCallback audioRecordingCallback;
        if (this.f24789c.getAndSet(true)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29 && (audioRecordingCallback = this.f24797k) != null) {
            C6715d.m28555d(this.f24787a, audioRecordingCallback);
        }
        this.f24787a.release();
    }

    @Override // p185i1.InterfaceC6398p
    /* JADX INFO: renamed from: b */
    public void mo27417b(InterfaceC6398p.a aVar, Executor executor) {
        boolean z10 = true;
        C12778g.m48590j(!this.f24790d.get(), "AudioStream can not be started when setCallback.");
        m27483f();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        C12778g.m48582b(z10, "executor can't be null with non-null callback.");
        this.f24794h = aVar;
        this.f24795i = executor;
        if (Build.VERSION.SDK_INT >= 29) {
            AudioManager.AudioRecordingCallback audioRecordingCallback = this.f24797k;
            if (audioRecordingCallback != null) {
                C6715d.m28555d(this.f24787a, audioRecordingCallback);
            }
            if (aVar == null) {
                return;
            }
            if (this.f24797k == null) {
                this.f24797k = new a();
            }
            C6715d.m28554c(this.f24787a, executor, this.f24797k);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m27483f() {
        C12778g.m48590j(!this.f24789c.get(), "AudioStream has been released.");
    }

    /* JADX INFO: renamed from: g */
    public final void m27484g() {
        C12778g.m48590j(this.f24790d.get(), "AudioStream has not been started.");
    }

    /* JADX INFO: renamed from: k */
    public final long m27485k() {
        long jM27489c;
        if (this.f24798l) {
            jM27489c = -1;
        } else {
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            if (C6713b.m28550b(this.f24787a, audioTimestamp, 0) == 0) {
                jM27489c = C6402t.m27489c(this.f24788b.mo27398e(), this.f24796j, audioTimestamp);
                if (Math.abs(jM27489c - System.nanoTime()) > f24786m) {
                    this.f24798l = true;
                }
            } else {
                C5555r1.m25300l("AudioStreamImpl", "Unable to get audio timestamp");
            }
            jM27489c = -1;
        }
        return jM27489c == -1 ? System.nanoTime() : jM27489c;
    }

    /* JADX INFO: renamed from: o */
    public void m27486o(final boolean z10) {
        Executor executor = this.f24795i;
        final InterfaceC6398p.a aVar = this.f24794h;
        if (executor == null || aVar == null || Objects.equals(this.f24791e.getAndSet(Boolean.valueOf(z10)), Boolean.valueOf(z10))) {
            return;
        }
        executor.execute(new Runnable() { // from class: i1.r
            @Override // java.lang.Runnable
            public final void run() {
                aVar.mo27469a(z10);
            }
        });
    }

    @Override // p185i1.InterfaceC6398p
    public InterfaceC6398p.c read(ByteBuffer byteBuffer) {
        long jM27485k;
        m27483f();
        m27484g();
        int i10 = this.f24787a.read(byteBuffer, this.f24792f);
        if (i10 > 0) {
            byteBuffer.limit(i10);
            jM27485k = m27485k();
            this.f24796j += C6402t.m27493g(i10, this.f24793g);
        } else {
            jM27485k = 0;
        }
        return InterfaceC6398p.c.m27471c(i10, jM27485k);
    }

    @Override // p185i1.InterfaceC6398p
    public void start() throws InterfaceC6398p.b {
        m27483f();
        if (this.f24790d.getAndSet(true)) {
            return;
        }
        if (m27481m()) {
            m27476e(this.f24787a);
        }
        this.f24787a.startRecording();
        boolean z10 = false;
        if (this.f24787a.getRecordingState() != 3) {
            this.f24790d.set(false);
            throw new InterfaceC6398p.b("Unable to start AudioRecord with state: " + this.f24787a.getRecordingState());
        }
        this.f24796j = 0L;
        this.f24798l = false;
        this.f24791e.set(null);
        if (Build.VERSION.SDK_INT >= 29) {
            AudioRecordingConfiguration audioRecordingConfigurationM28552a = C6715d.m28552a(this.f24787a);
            z10 = audioRecordingConfigurationM28552a != null && C6715d.m28553b(audioRecordingConfigurationM28552a);
        }
        m27486o(z10);
    }

    @Override // p185i1.InterfaceC6398p
    @SuppressLint({"MissingPermission"})
    public void stop() {
        m27483f();
        if (this.f24790d.getAndSet(false)) {
            this.f24787a.stop();
            if (this.f24787a.getRecordingState() != 1) {
                C5555r1.m25300l("AudioStreamImpl", "Failed to stop AudioRecord with state: " + this.f24787a.getRecordingState());
            }
            if (m27481m()) {
                this.f24787a.release();
                this.f24787a = m27479j(this.f24792f, this.f24788b, null);
            }
        }
    }
}
