package p326o6;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p115ew.AbstractC4734k;
import p115ew.AbstractC4736l;
import p115ew.C4717b0;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4733j0;
import p124f7.C4949d;
import p124f7.C4953f;
import p124f7.C4958h0;
import p124f7.C4963l;
import p140fu.C5447c;
import p634zt.C13927a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: o6.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\b\u0005*\u0001a\b\u0000\u0018\u0000 d2\u00060\u0001j\u0002`\u0002:\u0004;8:6B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0012J#\u0010 \u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001cR\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u001e2\n\u0010%\u001a\u00060$R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0012J\u000f\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b*\u0010#J\u000f\u0010+\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0012J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010\u0019J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0012J\u001e\u00101\u001a\b\u0018\u000100R\u00020\u00002\u0006\u0010-\u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\b\u0018\u00010\u001cR\u00020\u00002\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010\"R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\"R\u0014\u0010=\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00107R\u0014\u0010?\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00107R\u0014\u0010A\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00107R$\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u00060$R\u00020\u00000B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010N\u001a\u00060Jj\u0002`K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00109R\u0016\u0010R\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010\"R\u0018\u0010U\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0016\u0010\\\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010WR\u0016\u0010^\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010WR\u0016\u0010`\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010WR\u0014\u0010\u0004\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006e"}, m29992d2 = {"Lo6/d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lew/k;", "fileSystem", "Lew/b0;", "directory", "Lkotlin/coroutines/CoroutineContext;", "cleanupCoroutineContext", BuildConfig.FLAVOR, "maxSize", BuildConfig.FLAVOR, "appVersion", "valueCount", "<init>", "(Lew/k;Lew/b0;Lkotlin/coroutines/CoroutineContext;JII)V", BuildConfig.FLAVOR, "Q", "()V", "Lew/f;", "L", "()Lew/f;", BuildConfig.FLAVOR, "line", "T", "(Ljava/lang/String;)V", "O", "e0", "Lo6/d$b;", "editor", BuildConfig.FLAVOR, "success", "w", "(Lo6/d$b;Z)V", "I", "()Z", "Lo6/d$c;", "entry", "Y", "(Lo6/d$c;)Z", "u", "c0", "b0", "y", "K", "key", "d0", "E", "Lo6/d$d;", "A", "(Ljava/lang/String;)Lo6/d$d;", "z", "(Ljava/lang/String;)Lo6/d$b;", "close", "a", "Lew/b0;", "b", "J", "c", "d", "e", "journalFile", "f", "journalFileTmp", "g", "journalFileBackup", BuildConfig.FLAVOR, "h", "Ljava/util/Map;", "lruEntries", "Lav/p0;", "i", "Lav/p0;", "cleanupScope", BuildConfig.FLAVOR, "Lkotlinx/atomicfu/locks/SynchronizedObject;", "j", "Ljava/lang/Object;", "lock", "k", "size", "l", "operationsSinceRewrite", "m", "Lew/f;", "journalWriter", "n", "Z", "hasJournalErrors", "o", "initialized", "p", "closed", "q", "mostRecentTrimFailed", "r", "mostRecentRebuildFailed", "o6/d$e", "s", "Lo6/d$e;", "t", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9096d implements AutoCloseable {

    /* JADX INFO: renamed from: u */
    @NotNull
    public static final Regex f34626u = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 directory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long maxSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int appVersion;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int valueCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 journalFile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 journalFileTmp;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 journalFileBackup;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<String, c> lruEntries;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 cleanupScope;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long size;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int operationsSinceRewrite;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4724f journalWriter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean hasJournalErrors;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean initialized;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean mostRecentTrimFailed;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean mostRecentRebuildFailed;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final e fileSystem;

    /* JADX INFO: renamed from: o6.d$b */
    @Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m29992d2 = {"Lo6/d$b;", BuildConfig.FLAVOR, "Lo6/d$c;", "Lo6/d;", "entry", "<init>", "(Lo6/d;Lo6/d$c;)V", BuildConfig.FLAVOR, "index", "Lew/b0;", "f", "(I)Lew/b0;", BuildConfig.FLAVOR, "e", "()V", "b", "Lo6/d$d;", "c", "()Lo6/d$d;", "a", BuildConfig.FLAVOR, "success", "d", "(Z)V", "Lo6/d$c;", "g", "()Lo6/d$c;", "Z", "closed", BuildConfig.FLAVOR, "[Z", "h", "()[Z", "written", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final c entry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean closed;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final boolean[] written;

        public b(c cVar) {
            this.entry = cVar;
            this.written = new boolean[C9096d.this.valueCount];
        }

        /* JADX INFO: renamed from: a */
        public final void m37247a() {
            m37250d(false);
        }

        /* JADX INFO: renamed from: b */
        public final void m37248b() {
            m37250d(true);
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final d m37249c() {
            d dVarM37230A;
            Object obj = C9096d.this.lock;
            C9096d c9096d = C9096d.this;
            synchronized (obj) {
                m37248b();
                dVarM37230A = c9096d.m37230A(this.entry.getKey());
            }
            return dVarM37230A;
        }

        /* JADX INFO: renamed from: d */
        public final void m37250d(boolean success) {
            Object obj = C9096d.this.lock;
            C9096d c9096d = C9096d.this;
            synchronized (obj) {
                try {
                    if (this.closed) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.m30301c(this.entry.getCurrentEditor(), this)) {
                        c9096d.m37244w(this, success);
                    }
                    this.closed = true;
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m37251e() {
            if (Intrinsics.m30301c(this.entry.getCurrentEditor(), this)) {
                this.entry.m37267m(true);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C4717b0 m37252f(int index) {
            C4717b0 c4717b0;
            Object obj = C9096d.this.lock;
            C9096d c9096d = C9096d.this;
            synchronized (obj) {
                if (this.closed) {
                    throw new IllegalStateException("editor is closed");
                }
                this.written[index] = true;
                C4717b0 c4717b1 = this.entry.m37257c().get(index);
                C4963l.m23772b(c9096d.fileSystem, c4717b1, false, 2, null);
                c4717b0 = c4717b1;
            }
            return c4717b0;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final c getEntry() {
            return this.entry;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean[] getWritten() {
            return this.written;
        }
    }

    /* JADX INFO: renamed from: o6.d$c */
    @Metadata(m29991d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0013\u0010\"R'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b \u0010\"R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R(\u00105\u001a\b\u0018\u000100R\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u00101\u001a\u0004\b\u0018\u00102\"\u0004\b3\u00104R\"\u0010;\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:¨\u0006<"}, m29992d2 = {"Lo6/d$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "key", "<init>", "(Lo6/d;Ljava/lang/String;)V", BuildConfig.FLAVOR, "strings", BuildConfig.FLAVOR, "j", "(Ljava/util/List;)V", "Lew/f;", "writer", "o", "(Lew/f;)V", "Lo6/d$d;", "Lo6/d;", "n", "()Lo6/d$d;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", BuildConfig.FLAVOR, "b", "[J", "e", "()[J", "lengths", "Ljava/util/ArrayList;", "Lew/b0;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "cleanFiles", "dirtyFiles", BuildConfig.FLAVOR, "Z", "g", "()Z", "l", "(Z)V", "readable", "f", "h", "m", "zombie", "Lo6/d$b;", "Lo6/d$b;", "()Lo6/d$b;", "i", "(Lo6/d$b;)V", "currentEditor", BuildConfig.FLAVOR, "I", "()I", "k", "(I)V", "lockingSnapshotCount", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final long[] lengths;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<C4717b0> cleanFiles;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<C4717b0> dirtyFiles;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean readable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean zombie;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        public b currentEditor;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int lockingSnapshotCount;

        public c(String str) {
            this.key = str;
            this.lengths = new long[C9096d.this.valueCount];
            this.cleanFiles = new ArrayList<>(C9096d.this.valueCount);
            this.dirtyFiles = new ArrayList<>(C9096d.this.valueCount);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i10 = C9096d.this.valueCount;
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(i11);
                this.cleanFiles.add(C9096d.this.directory.m22316p(sb2.toString()));
                sb2.append(".tmp");
                this.dirtyFiles.add(C9096d.this.directory.m22316p(sb2.toString()));
                sb2.setLength(length);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final ArrayList<C4717b0> m37255a() {
            return this.cleanFiles;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getCurrentEditor() {
            return this.currentEditor;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final ArrayList<C4717b0> m37257c() {
            return this.dirtyFiles;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final long[] getLengths() {
            return this.lengths;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLockingSnapshotCount() {
            return this.lockingSnapshotCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getReadable() {
            return this.readable;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getZombie() {
            return this.zombie;
        }

        /* JADX INFO: renamed from: i */
        public final void m37263i(@Nullable b bVar) {
            this.currentEditor = bVar;
        }

        /* JADX INFO: renamed from: j */
        public final void m37264j(@NotNull List<String> strings) throws IOException {
            if (strings.size() != C9096d.this.valueCount) {
                throw new IOException("unexpected journal line: " + strings);
            }
            try {
                int size = strings.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.lengths[i10] = Long.parseLong(strings.get(i10));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + strings);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m37265k(int i10) {
            this.lockingSnapshotCount = i10;
        }

        /* JADX INFO: renamed from: l */
        public final void m37266l(boolean z10) {
            this.readable = z10;
        }

        /* JADX INFO: renamed from: m */
        public final void m37267m(boolean z10) {
            this.zombie = z10;
        }

        @Nullable
        /* JADX INFO: renamed from: n */
        public final d m37268n() {
            if (!this.readable || this.currentEditor != null || this.zombie) {
                return null;
            }
            ArrayList<C4717b0> arrayList = this.cleanFiles;
            C9096d c9096d = C9096d.this;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!c9096d.fileSystem.m22512m(arrayList.get(i10))) {
                    try {
                        c9096d.m37238Y(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.lockingSnapshotCount++;
            return C9096d.this.new d(this);
        }

        /* JADX INFO: renamed from: o */
        public final void m37269o(@NotNull InterfaceC4724f writer) {
            for (long j10 : this.lengths) {
                writer.writeByte(32).mo22360A1(j10);
            }
        }
    }

    /* JADX INFO: renamed from: o6.d$d */
    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0005\u001a\u00060\u0003R\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lo6/d$d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lo6/d$c;", "Lo6/d;", "entry", "<init>", "(Lo6/d;Lo6/d$c;)V", BuildConfig.FLAVOR, "index", "Lew/b0;", "b", "(I)Lew/b0;", BuildConfig.FLAVOR, "close", "()V", "Lo6/d$b;", "a", "()Lo6/d$b;", "Lo6/d$c;", "getEntry", "()Lo6/d$c;", BuildConfig.FLAVOR, "Z", "closed", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class d implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final c entry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean closed;

        public d(c cVar) {
            this.entry = cVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final b m37270a() {
            b bVarM37246z;
            Object obj = C9096d.this.lock;
            C9096d c9096d = C9096d.this;
            synchronized (obj) {
                close();
                bVarM37246z = c9096d.m37246z(this.entry.getKey());
            }
            return bVarM37246z;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C4717b0 m37271b(int index) {
            if (this.closed) {
                throw new IllegalStateException("snapshot is closed");
            }
            return this.entry.m37255a().get(index);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Object obj = C9096d.this.lock;
            C9096d c9096d = C9096d.this;
            synchronized (obj) {
                try {
                    c cVar = this.entry;
                    cVar.m37265k(cVar.getLockingSnapshotCount() - 1);
                    if (this.entry.getLockingSnapshotCount() == 0 && this.entry.getZombie()) {
                        c9096d.m37238Y(this.entry);
                    }
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o6.d$e */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"o6/d$e", "Lew/l;", "Lew/b0;", "file", BuildConfig.FLAVOR, "mustCreate", "Lew/j0;", "u", "(Lew/b0;Z)Lew/j0;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e extends AbstractC4736l {
        public e(AbstractC4734k abstractC4734k) {
            super(abstractC4734k);
        }

        @Override // p115ew.AbstractC4736l, p115ew.AbstractC4734k
        /* JADX INFO: renamed from: u */
        public InterfaceC4733j0 mo22518u(C4717b0 file, boolean mustCreate) {
            C4717b0 c4717b0M22313k = file.m22313k();
            if (c4717b0M22313k != null) {
                m22507d(c4717b0M22313k);
            }
            return super.mo22518u(file, mustCreate);
        }
    }

    /* JADX INFO: renamed from: o6.d$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.disk.DiskLruCache$launchCleanup$1", m26366f = "DiskLruCache.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34662t;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C9096d.this.new f(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f34662t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Object obj2 = C9096d.this.lock;
            C9096d c9096d = C9096d.this;
            synchronized (obj2) {
                if (!c9096d.initialized || c9096d.closed) {
                    return Unit.f28062a;
                }
                try {
                    c9096d.m37240c0();
                } catch (IOException unused) {
                    c9096d.mostRecentTrimFailed = true;
                }
                try {
                    if (c9096d.m37232I()) {
                        c9096d.m37242e0();
                    }
                } catch (IOException unused2) {
                    c9096d.mostRecentRebuildFailed = true;
                    c9096d.journalWriter = C4751v.m22555b(C4751v.m22554a());
                }
                return Unit.f28062a;
            }
        }
    }

    public C9096d(@NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 c4717b0, @NotNull CoroutineContext coroutineContext, long j10, int i10, int i11) {
        this.directory = c4717b0;
        this.maxSize = j10;
        this.appVersion = i10;
        this.valueCount = i11;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = c4717b0.m22316p("journal");
        this.journalFileTmp = c4717b0.m22316p("journal.tmp");
        this.journalFileBackup = c4717b0.m22316p("journal.bkp");
        this.lruEntries = C4949d.m23724b(0, 0.0f, 3, null);
        CoroutineContext coroutineContextPlus = coroutineContext.plus(C1063z2.m5969b(null, 1, null));
        AbstractC1003l0 abstractC1003l0M23745j = C4958h0.m23745j(coroutineContext);
        this.cleanupScope = C1025q0.m5911a(coroutineContextPlus.plus(AbstractC1003l0.m5815T(abstractC1003l0M23745j == null ? C4953f.m23735a() : abstractC1003l0M23745j, 1, null, 2, null)));
        this.lock = new Object();
        this.fileSystem = new e(abstractC4734k);
    }

    /* JADX INFO: renamed from: N */
    public static final Unit m37214N(C9096d c9096d, IOException iOException) {
        c9096d.hasJournalErrors = true;
        return Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: A */
    public final d m37230A(@NotNull String key) {
        d dVarM37268n;
        synchronized (this.lock) {
            m37243u();
            m37241d0(key);
            m37231E();
            c cVar = this.lruEntries.get(key);
            if (cVar != null && (dVarM37268n = cVar.m37268n()) != null) {
                this.operationsSinceRewrite++;
                InterfaceC4724f interfaceC4724f = this.journalWriter;
                Intrinsics.checkNotNull(interfaceC4724f);
                interfaceC4724f.mo22363D0("READ");
                interfaceC4724f.writeByte(32);
                interfaceC4724f.mo22363D0(key);
                interfaceC4724f.writeByte(10);
                interfaceC4724f.flush();
                if (m37232I()) {
                    m37233K();
                }
                return dVarM37268n;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m37231E() {
        synchronized (this.lock) {
            try {
                if (this.initialized) {
                    return;
                }
                this.fileSystem.m22510h(this.journalFileTmp);
                if (this.fileSystem.m22512m(this.journalFileBackup)) {
                    if (this.fileSystem.m22512m(this.journalFile)) {
                        this.fileSystem.m22510h(this.journalFileBackup);
                    } else {
                        this.fileSystem.mo22506c(this.journalFileBackup, this.journalFile);
                    }
                }
                if (this.fileSystem.m22512m(this.journalFile)) {
                    try {
                        m37236Q();
                        m37235O();
                        this.initialized = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            m37245y();
                            this.closed = false;
                            m37242e0();
                            this.initialized = true;
                            Unit unit = Unit.f28062a;
                        } catch (Throwable th2) {
                            this.closed = false;
                            throw th2;
                        }
                    }
                }
                m37242e0();
                this.initialized = true;
                Unit unit2 = Unit.f28062a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final boolean m37232I() {
        return this.operationsSinceRewrite >= 2000;
    }

    /* JADX INFO: renamed from: K */
    public final void m37233K() {
        C0997k.m5804d(this.cleanupScope, null, null, new f(null), 3, null);
    }

    /* JADX INFO: renamed from: L */
    public final InterfaceC4724f m37234L() {
        return C4751v.m22555b(new C9097e(this.fileSystem.m22504a(this.journalFile), new Function1() { // from class: o6.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9096d.m37214N(this.f34624a, (IOException) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: O */
    public final void m37235O() {
        Iterator<c> it = this.lruEntries.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            c next = it.next();
            int i10 = 0;
            if (next.getCurrentEditor() == null) {
                int i11 = this.valueCount;
                while (i10 < i11) {
                    j10 += next.getLengths()[i10];
                    i10++;
                }
            } else {
                next.m37263i(null);
                int i12 = this.valueCount;
                while (i10 < i12) {
                    this.fileSystem.m22510h(next.m37255a().get(i10));
                    this.fileSystem.m22510h(next.m37257c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.size = j10;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX INFO: renamed from: Q */
    public final void m37236Q() throws Throwable {
        InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(this.fileSystem.mo22519w(this.journalFile));
        try {
            String strMo22388b1 = interfaceC4726gM22556c.mo22388b1();
            String strMo22388b2 = interfaceC4726gM22556c.mo22388b1();
            String strMo22388b3 = interfaceC4726gM22556c.mo22388b1();
            String strMo22388b4 = interfaceC4726gM22556c.mo22388b1();
            String strMo22388b5 = interfaceC4726gM22556c.mo22388b1();
            if (!Intrinsics.m30301c("libcore.io.DiskLruCache", strMo22388b1) || !Intrinsics.m30301c("1", strMo22388b2) || !Intrinsics.m30301c(String.valueOf(this.appVersion), strMo22388b3) || !Intrinsics.m30301c(String.valueOf(this.valueCount), strMo22388b4) || strMo22388b5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strMo22388b1 + ", " + strMo22388b2 + ", " + strMo22388b3 + ", " + strMo22388b4 + ", " + strMo22388b5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    m37237T(interfaceC4726gM22556c.mo22388b1());
                    i10++;
                } catch (EOFException unused) {
                    this.operationsSinceRewrite = i10 - this.lruEntries.size();
                    if (interfaceC4726gM22556c.mo22391c2()) {
                        this.journalWriter = m37234L();
                    } else {
                        m37242e0();
                    }
                    Unit unit = Unit.f28062a;
                    if (interfaceC4726gM22556c != null) {
                        try {
                            interfaceC4726gM22556c.close();
                        } catch (Throwable th2) {
                            th = th2;
                            if (th != null) {
                                throw th;
                            }
                        }
                    }
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC4726gM22556c != null) {
                try {
                    interfaceC4726gM22556c.close();
                } catch (Throwable th4) {
                    C13927a.m52660a(th, th4);
                }
            }
            if (th != null) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m37237T(String line) throws IOException {
        String strSubstring;
        int iM0 = StringsKt.m30506m0(line, ' ', 0, false, 6, null);
        if (iM0 == -1) {
            throw new IOException("unexpected journal line: " + line);
        }
        int i10 = iM0 + 1;
        int iM1 = StringsKt.m30506m0(line, ' ', i10, false, 4, null);
        if (iM1 == -1) {
            strSubstring = line.substring(i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (iM0 == 6 && C7318x.m30637T(line, "REMOVE", false, 2, null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = line.substring(i10, iM1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        Map<String, c> map = this.lruEntries;
        c cVar = map.get(strSubstring);
        if (cVar == null) {
            cVar = new c(strSubstring);
            map.put(strSubstring, cVar);
        }
        c cVar2 = cVar;
        if (iM1 != -1 && iM0 == 5 && C7318x.m30637T(line, "CLEAN", false, 2, null)) {
            String strSubstring2 = line.substring(iM1 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            List<String> listN0 = StringsKt.m30463N0(strSubstring2, new char[]{' '}, false, 0, 6, null);
            cVar2.m37266l(true);
            cVar2.m37263i(null);
            cVar2.m37264j(listN0);
            return;
        }
        if (iM1 == -1 && iM0 == 5 && C7318x.m30637T(line, "DIRTY", false, 2, null)) {
            cVar2.m37263i(new b(cVar2));
            return;
        }
        if (iM1 == -1 && iM0 == 4 && C7318x.m30637T(line, "READ", false, 2, null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + line);
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m37238Y(c entry) {
        InterfaceC4724f interfaceC4724f;
        if (entry.getLockingSnapshotCount() > 0 && (interfaceC4724f = this.journalWriter) != null) {
            interfaceC4724f.mo22363D0("DIRTY");
            interfaceC4724f.writeByte(32);
            interfaceC4724f.mo22363D0(entry.getKey());
            interfaceC4724f.writeByte(10);
            interfaceC4724f.flush();
        }
        if (entry.getLockingSnapshotCount() > 0 || entry.getCurrentEditor() != null) {
            entry.m37267m(true);
            return true;
        }
        int i10 = this.valueCount;
        for (int i11 = 0; i11 < i10; i11++) {
            this.fileSystem.m22510h(entry.m37255a().get(i11));
            this.size -= entry.getLengths()[i11];
            entry.getLengths()[i11] = 0;
        }
        this.operationsSinceRewrite++;
        InterfaceC4724f interfaceC4724f2 = this.journalWriter;
        if (interfaceC4724f2 != null) {
            interfaceC4724f2.mo22363D0("REMOVE");
            interfaceC4724f2.writeByte(32);
            interfaceC4724f2.mo22363D0(entry.getKey());
            interfaceC4724f2.writeByte(10);
            interfaceC4724f2.flush();
        }
        this.lruEntries.remove(entry.getKey());
        if (m37232I()) {
            m37233K();
        }
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m37239b0() {
        for (c cVar : this.lruEntries.values()) {
            if (!cVar.getZombie()) {
                m37238Y(cVar);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m37240c0() {
        while (this.size > this.maxSize) {
            if (!m37239b0()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                if (this.initialized && !this.closed) {
                    for (c cVar : (c[]) this.lruEntries.values().toArray(new c[0])) {
                        b currentEditor = cVar.getCurrentEditor();
                        if (currentEditor != null) {
                            currentEditor.m37251e();
                        }
                    }
                    m37240c0();
                    C1025q0.m5916f(this.cleanupScope, null, 1, null);
                    InterfaceC4724f interfaceC4724f = this.journalWriter;
                    Intrinsics.checkNotNull(interfaceC4724f);
                    interfaceC4724f.close();
                    this.journalWriter = null;
                    this.closed = true;
                    Unit unit = Unit.f28062a;
                    return;
                }
                this.closed = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m37241d0(String key) {
        if (f34626u.m30443f(key)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + key + '\"').toString());
    }

    /* JADX INFO: renamed from: e0 */
    public final void m37242e0() {
        Throwable th2;
        synchronized (this.lock) {
            try {
                InterfaceC4724f interfaceC4724f = this.journalWriter;
                if (interfaceC4724f != null) {
                    interfaceC4724f.close();
                }
                InterfaceC4724f interfaceC4724fM22555b = C4751v.m22555b(this.fileSystem.mo22518u(this.journalFileTmp, false));
                try {
                    interfaceC4724fM22555b.mo22363D0("libcore.io.DiskLruCache").writeByte(10);
                    interfaceC4724fM22555b.mo22363D0("1").writeByte(10);
                    interfaceC4724fM22555b.mo22360A1(this.appVersion).writeByte(10);
                    interfaceC4724fM22555b.mo22360A1(this.valueCount).writeByte(10);
                    interfaceC4724fM22555b.writeByte(10);
                    for (c cVar : this.lruEntries.values()) {
                        if (cVar.getCurrentEditor() != null) {
                            interfaceC4724fM22555b.mo22363D0("DIRTY");
                            interfaceC4724fM22555b.writeByte(32);
                            interfaceC4724fM22555b.mo22363D0(cVar.getKey());
                            interfaceC4724fM22555b.writeByte(10);
                        } else {
                            interfaceC4724fM22555b.mo22363D0("CLEAN");
                            interfaceC4724fM22555b.writeByte(32);
                            interfaceC4724fM22555b.mo22363D0(cVar.getKey());
                            cVar.m37269o(interfaceC4724fM22555b);
                            interfaceC4724fM22555b.writeByte(10);
                        }
                    }
                    Unit unit = Unit.f28062a;
                    if (interfaceC4724fM22555b != null) {
                        try {
                            interfaceC4724fM22555b.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    if (interfaceC4724fM22555b != null) {
                        try {
                            interfaceC4724fM22555b.close();
                        } catch (Throwable th5) {
                            C13927a.m52660a(th4, th5);
                        }
                    }
                    th2 = th4;
                }
                if (th2 != null) {
                    throw th2;
                }
                if (this.fileSystem.m22512m(this.journalFile)) {
                    this.fileSystem.mo22506c(this.journalFile, this.journalFileBackup);
                    this.fileSystem.mo22506c(this.journalFileTmp, this.journalFile);
                    this.fileSystem.m22510h(this.journalFileBackup);
                } else {
                    this.fileSystem.mo22506c(this.journalFileTmp, this.journalFile);
                }
                this.journalWriter = m37234L();
                this.operationsSinceRewrite = 0;
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
                Unit unit2 = Unit.f28062a;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m37243u() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m37244w(b editor, boolean success) {
        synchronized (this.lock) {
            c entry = editor.getEntry();
            if (!Intrinsics.m30301c(entry.getCurrentEditor(), editor)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!success || entry.getZombie()) {
                int i10 = this.valueCount;
                for (int i11 = 0; i11 < i10; i11++) {
                    this.fileSystem.m22510h(entry.m37257c().get(i11));
                }
            } else {
                int i12 = this.valueCount;
                for (int i13 = 0; i13 < i12; i13++) {
                    if (editor.getWritten()[i13] && !this.fileSystem.m22512m(entry.m37257c().get(i13))) {
                        editor.m37247a();
                        return;
                    }
                }
                int i14 = this.valueCount;
                for (int i15 = 0; i15 < i14; i15++) {
                    C4717b0 c4717b0 = entry.m37257c().get(i15);
                    C4717b0 c4717b1 = entry.m37255a().get(i15);
                    if (this.fileSystem.m22512m(c4717b0)) {
                        this.fileSystem.mo22506c(c4717b0, c4717b1);
                    } else {
                        C4963l.m23772b(this.fileSystem, entry.m37255a().get(i15), false, 2, null);
                    }
                    long j10 = entry.getLengths()[i15];
                    Long size = this.fileSystem.m22514o(c4717b1).getSize();
                    long jLongValue = size != null ? size.longValue() : 0L;
                    entry.getLengths()[i15] = jLongValue;
                    this.size = (this.size - j10) + jLongValue;
                }
            }
            entry.m37263i(null);
            if (entry.getZombie()) {
                m37238Y(entry);
                return;
            }
            this.operationsSinceRewrite++;
            InterfaceC4724f interfaceC4724f = this.journalWriter;
            Intrinsics.checkNotNull(interfaceC4724f);
            if (success || entry.getReadable()) {
                entry.m37266l(true);
                interfaceC4724f.mo22363D0("CLEAN");
                interfaceC4724f.writeByte(32);
                interfaceC4724f.mo22363D0(entry.getKey());
                entry.m37269o(interfaceC4724f);
                interfaceC4724f.writeByte(10);
            } else {
                this.lruEntries.remove(entry.getKey());
                interfaceC4724f.mo22363D0("REMOVE");
                interfaceC4724f.writeByte(32);
                interfaceC4724f.mo22363D0(entry.getKey());
                interfaceC4724f.writeByte(10);
            }
            interfaceC4724f.flush();
            if (this.size > this.maxSize || m37232I()) {
                m37233K();
            }
            Unit unit = Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m37245y() throws IOException {
        close();
        C4963l.m23773c(this.fileSystem, this.directory);
    }

    @Nullable
    /* JADX INFO: renamed from: z */
    public final b m37246z(@NotNull String key) {
        synchronized (this.lock) {
            m37243u();
            m37241d0(key);
            m37231E();
            c cVar = this.lruEntries.get(key);
            if ((cVar != null ? cVar.getCurrentEditor() : null) != null) {
                return null;
            }
            if (cVar != null && cVar.getLockingSnapshotCount() != 0) {
                return null;
            }
            if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
                InterfaceC4724f interfaceC4724f = this.journalWriter;
                Intrinsics.checkNotNull(interfaceC4724f);
                interfaceC4724f.mo22363D0("DIRTY");
                interfaceC4724f.writeByte(32);
                interfaceC4724f.mo22363D0(key);
                interfaceC4724f.writeByte(10);
                interfaceC4724f.flush();
                if (this.hasJournalErrors) {
                    return null;
                }
                if (cVar == null) {
                    cVar = new c(key);
                    this.lruEntries.put(key, cVar);
                }
                b bVar = new b(cVar);
                cVar.m37263i(bVar);
                return bVar;
            }
            m37233K();
            return null;
        }
    }
}
