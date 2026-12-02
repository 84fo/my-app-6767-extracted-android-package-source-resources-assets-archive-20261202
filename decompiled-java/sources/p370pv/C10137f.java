package p370pv;

import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import okhttp3.internal.platform.C9733c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p115ew.AbstractC4736l;
import p115ew.AbstractC4740n;
import p115ew.C4717b0;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4733j0;
import p115ew.InterfaceC4737l0;
import p317nv.C9056n;
import p317nv.C9059q;
import p401qv.AbstractC10554a;
import p401qv.C10556c;
import p401qv.C10557d;
import p634zt.C13927a;
import p634zt.C13933d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: pv.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001r\u0018\u0000 u2\u00020\u00012\u00020\u00022\u00020\u0003:\u0004B>?:B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0013J\u000f\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001aJ\r\u0010#\u001a\u00020\u0011¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\u0011H\u0000¢\u0006\u0004\b$\u0010\u0013J\u001e\u0010&\u001a\b\u0018\u00010%R\u00020\u00002\u0006\u0010!\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\b\u0018\u00010)R\u00020\u00002\u0006\u0010!\u001a\u00020\u00172\b\b\u0002\u0010(\u001a\u00020\u000bH\u0007¢\u0006\u0004\b*\u0010+J#\u0010.\u001a\u00020\u00112\n\u0010,\u001a\u00060)R\u00020\u00002\u0006\u0010-\u001a\u00020\u001cH\u0000¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0017¢\u0006\u0004\b0\u00101J\u001b\u00104\u001a\u00020\u001c2\n\u00103\u001a\u000602R\u00020\u0000H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u0010\u0013J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\u0013J\r\u00108\u001a\u00020\u0011¢\u0006\u0004\b8\u0010\u0013J\r\u00109\u001a\u00020\u0011¢\u0006\u0004\b9\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0015R\u001a\u0010\n\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010\u0015\u001a\u0004\b@\u0010AR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER*\u0010\f\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010;R\u0014\u0010P\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010;R\u0014\u0010R\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010;R\u0016\u0010T\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010HR\u0018\u0010W\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR>\u0010^\u001a&\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u000602R\u00020\u00000Xj\u0012\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u000602R\u00020\u0000`Y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\u0015R\u0016\u0010b\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010aR\u0016\u0010c\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010aR\u0016\u0010d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010aR\"\u0010h\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010a\u001a\u0004\be\u0010\u001e\"\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010aR\u0016\u0010l\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010aR\u0016\u0010m\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010HR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010t\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010s¨\u0006v"}, m29992d2 = {"Lpv/f;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", BuildConfig.FLAVOR, "Lew/k;", "fileSystem", "Lew/b0;", "directory", BuildConfig.FLAVOR, "appVersion", "valueCount", BuildConfig.FLAVOR, "maxSize", "Lqv/d;", "taskRunner", "<init>", "(Lew/k;Lew/b0;IIJLqv/d;)V", BuildConfig.FLAVOR, "N", "()V", "Lew/f;", "I", "()Lew/f;", BuildConfig.FLAVOR, "line", "O", "(Ljava/lang/String;)V", "L", BuildConfig.FLAVOR, "E", "()Z", "m", "b0", "key", "d0", "A", "Q", "Lpv/f$d;", "s", "(Ljava/lang/String;)Lpv/f$d;", "expectedSequenceNumber", "Lpv/f$b;", "p", "(Ljava/lang/String;J)Lpv/f$b;", "editor", "success", "n", "(Lpv/f$b;Z)V", "T", "(Ljava/lang/String;)Z", "Lpv/f$c;", "entry", "Y", "(Lpv/f$c;)Z", "flush", "close", "c0", "o", "a", "Lew/b0;", "w", "()Lew/b0;", "b", "c", "z", "()I", "d", "Lew/k;", "y", "()Lew/k;", "value", "e", "J", "getMaxSize", "()J", "setMaxSize", "(J)V", "f", "journalFile", "g", "journalFileTmp", "h", "journalFileBackup", "i", "size", "j", "Lew/f;", "journalWriter", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "k", "Ljava/util/LinkedHashMap;", "getLruEntries$okhttp", "()Ljava/util/LinkedHashMap;", "lruEntries", "l", "redundantOpCount", "Z", "hasJournalErrors", "civilizedFileSystem", "initialized", "u", "setClosed$okhttp", "(Z)V", "closed", "q", "mostRecentTrimFailed", "r", "mostRecentRebuildFailed", "nextSequenceNumber", "Lqv/c;", "t", "Lqv/c;", "cleanupQueue", "pv/f$e", "Lpv/f$e;", "cleanupTask", "v", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10137f implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 directory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int appVersion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int valueCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4734k fileSystem;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long maxSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 journalFile;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 journalFileTmp;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 journalFileBackup;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long size;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4724f journalWriter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, c> lruEntries;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int redundantOpCount;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean hasJournalErrors;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean civilizedFileSystem;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean initialized;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean mostRecentTrimFailed;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean mostRecentRebuildFailed;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public long nextSequenceNumber;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C10556c cleanupQueue;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final e cleanupTask;

    /* JADX INFO: renamed from: w */
    @NotNull
    public static final String f38020w = "journal";

    /* JADX INFO: renamed from: x */
    @NotNull
    public static final String f38021x = "journal.tmp";

    /* JADX INFO: renamed from: y */
    @NotNull
    public static final String f38022y = "journal.bkp";

    /* JADX INFO: renamed from: z */
    @NotNull
    public static final String f38023z = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: A */
    @NotNull
    public static final String f38012A = "1";

    /* JADX INFO: renamed from: B */
    public static final long f38013B = -1;

    /* JADX INFO: renamed from: C */
    @NotNull
    public static final Regex f38014C = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: D */
    @NotNull
    public static final String f38015D = "CLEAN";

    /* JADX INFO: renamed from: E */
    @NotNull
    public static final String f38016E = "DIRTY";

    /* JADX INFO: renamed from: F */
    @NotNull
    public static final String f38017F = "REMOVE";

    /* JADX INFO: renamed from: G */
    @NotNull
    public static final String f38018G = "READ";

    /* JADX INFO: renamed from: pv.f$b */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\tJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\tR\u001e\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lpv/f$b;", BuildConfig.FLAVOR, "Lpv/f$c;", "Lpv/f;", "entry", "<init>", "(Lpv/f;Lpv/f$c;)V", BuildConfig.FLAVOR, "d", "()V", BuildConfig.FLAVOR, "index", "Lew/j0;", "g", "(I)Lew/j0;", "c", "b", "a", "Lpv/f$c;", "e", "()Lpv/f$c;", BuildConfig.FLAVOR, "[Z", "f", "()[Z", "written", BuildConfig.FLAVOR, "Z", "done", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final c entry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final boolean[] written;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean done;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C10137f f38048d;

        public b(@NotNull C10137f c10137f, c entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.f38048d = c10137f;
            this.entry = entry;
            this.written = entry.getReadable() ? null : new boolean[c10137f.getValueCount()];
        }

        /* JADX INFO: renamed from: h */
        public static final Unit m40400h(C10137f c10137f, b bVar, IOException it) {
            Intrinsics.checkNotNullParameter(it, "it");
            synchronized (c10137f) {
                bVar.m40403d();
            }
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: b */
        public final void m40401b() {
            C10137f c10137f = this.f38048d;
            synchronized (c10137f) {
                try {
                    if (this.done) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.m30301c(this.entry.getCurrentEditor(), this)) {
                        c10137f.m40391n(this, false);
                    }
                    this.done = true;
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m40402c() {
            C10137f c10137f = this.f38048d;
            synchronized (c10137f) {
                try {
                    if (this.done) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.m30301c(this.entry.getCurrentEditor(), this)) {
                        c10137f.m40391n(this, true);
                    }
                    this.done = true;
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m40403d() {
            if (Intrinsics.m30301c(this.entry.getCurrentEditor(), this)) {
                if (this.f38048d.civilizedFileSystem) {
                    this.f38048d.m40391n(this, false);
                } else {
                    this.entry.m40423q(true);
                }
            }
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final c getEntry() {
            return this.entry;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean[] getWritten() {
            return this.written;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final InterfaceC4733j0 m40406g(int index) {
            final C10137f c10137f = this.f38048d;
            synchronized (c10137f) {
                if (this.done) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!Intrinsics.m30301c(this.entry.getCurrentEditor(), this)) {
                    return C4751v.m22554a();
                }
                if (!this.entry.getReadable()) {
                    boolean[] zArr = this.written;
                    Intrinsics.checkNotNull(zArr);
                    zArr[index] = true;
                }
                try {
                    return new C10139h(c10137f.getFileSystem().m22517s(this.entry.m40409c().get(index)), new Function1() { // from class: pv.g
                        @Override // p638kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C10137f.b.m40400h(c10137f, this, (IOException) obj);
                        }
                    });
                } catch (FileNotFoundException unused) {
                    return C4751v.m22554a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: pv.f$c */
    @Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)R \u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b'\u0010)R\"\u00102\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R(\u0010<\u001a\b\u0018\u000107R\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u00108\u001a\u0004\b \u00109\"\u0004\b:\u0010;R\"\u0010B\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b3\u0010?\"\u0004\b@\u0010AR\"\u0010H\u001a\u00020C8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010D\u001a\u0004\b=\u0010E\"\u0004\bF\u0010G¨\u0006I"}, m29992d2 = {"Lpv/f$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "key", "<init>", "(Lpv/f;Ljava/lang/String;)V", BuildConfig.FLAVOR, "strings", BuildConfig.FLAVOR, "m", "(Ljava/util/List;)V", "Lew/f;", "writer", "s", "(Lew/f;)V", "Lpv/f$d;", "Lpv/f;", "r", "()Lpv/f$d;", BuildConfig.FLAVOR, "j", "(Ljava/util/List;)Ljava/lang/Void;", BuildConfig.FLAVOR, "index", "Lew/l0;", "k", "(I)Lew/l0;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", BuildConfig.FLAVOR, "b", "[J", "e", "()[J", "lengths", BuildConfig.FLAVOR, "Lew/b0;", "c", "Ljava/util/List;", "()Ljava/util/List;", "cleanFiles", "dirtyFiles", BuildConfig.FLAVOR, "Z", "g", "()Z", "o", "(Z)V", "readable", "f", "i", "q", "zombie", "Lpv/f$b;", "Lpv/f$b;", "()Lpv/f$b;", "l", "(Lpv/f$b;)V", "currentEditor", "h", "I", "()I", "n", "(I)V", "lockingSourceCount", BuildConfig.FLAVOR, "J", "()J", "p", "(J)V", "sequenceNumber", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final long[] lengths;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<C4717b0> cleanFiles;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<C4717b0> dirtyFiles;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean readable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean zombie;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        public b currentEditor;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int lockingSourceCount;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public long sequenceNumber;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C10137f f38058j;

        /* JADX INFO: renamed from: pv.f$c$a */
        @Metadata(m29991d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m29992d2 = {"pv/f$c$a", "Lew/n;", BuildConfig.FLAVOR, "close", "()V", BuildConfig.FLAVOR, "b", "Z", "closed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends AbstractC4740n {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public boolean closed;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C10137f f38060c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ c f38061d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC4737l0 interfaceC4737l0, C10137f c10137f, c cVar) {
                super(interfaceC4737l0);
                this.f38060c = c10137f;
                this.f38061d = cVar;
            }

            @Override // p115ew.AbstractC4740n, p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.closed) {
                    return;
                }
                this.closed = true;
                C10137f c10137f = this.f38060c;
                c cVar = this.f38061d;
                synchronized (c10137f) {
                    try {
                        cVar.m40420n(cVar.getLockingSourceCount() - 1);
                        if (cVar.getLockingSourceCount() == 0 && cVar.getZombie()) {
                            c10137f.m40386Y(cVar);
                        }
                        Unit unit = Unit.f28062a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public c(@NotNull C10137f c10137f, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f38058j = c10137f;
            this.key = key;
            this.lengths = new long[c10137f.getValueCount()];
            this.cleanFiles = new ArrayList();
            this.dirtyFiles = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            int valueCount = c10137f.getValueCount();
            for (int i10 = 0; i10 < valueCount; i10++) {
                sb2.append(i10);
                List<C4717b0> list = this.cleanFiles;
                C4717b0 directory = this.f38058j.getDirectory();
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                list.add(directory.m22316p(string));
                sb2.append(".tmp");
                List<C4717b0> list2 = this.dirtyFiles;
                C4717b0 directory2 = this.f38058j.getDirectory();
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                list2.add(directory2.m22316p(string2));
                sb2.setLength(length);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<C4717b0> m40407a() {
            return this.cleanFiles;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getCurrentEditor() {
            return this.currentEditor;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final List<C4717b0> m40409c() {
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
        public final int getLockingSourceCount() {
            return this.lockingSourceCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getReadable() {
            return this.readable;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final long getSequenceNumber() {
            return this.sequenceNumber;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getZombie() {
            return this.zombie;
        }

        /* JADX INFO: renamed from: j */
        public final Void m40416j(List<String> strings) throws IOException {
            throw new IOException("unexpected journal line: " + strings);
        }

        /* JADX INFO: renamed from: k */
        public final InterfaceC4737l0 m40417k(int index) {
            InterfaceC4737l0 interfaceC4737l0Mo22519w = this.f38058j.getFileSystem().mo22519w(this.cleanFiles.get(index));
            if (this.f38058j.civilizedFileSystem) {
                return interfaceC4737l0Mo22519w;
            }
            this.lockingSourceCount++;
            return new a(interfaceC4737l0Mo22519w, this.f38058j, this);
        }

        /* JADX INFO: renamed from: l */
        public final void m40418l(@Nullable b bVar) {
            this.currentEditor = bVar;
        }

        /* JADX INFO: renamed from: m */
        public final void m40419m(@NotNull List<String> strings) throws IOException {
            Intrinsics.checkNotNullParameter(strings, "strings");
            if (strings.size() != this.f38058j.getValueCount()) {
                m40416j(strings);
                throw new C13933d();
            }
            try {
                int size = strings.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.lengths[i10] = Long.parseLong(strings.get(i10));
                }
            } catch (NumberFormatException unused) {
                m40416j(strings);
                throw new C13933d();
            }
        }

        /* JADX INFO: renamed from: n */
        public final void m40420n(int i10) {
            this.lockingSourceCount = i10;
        }

        /* JADX INFO: renamed from: o */
        public final void m40421o(boolean z10) {
            this.readable = z10;
        }

        /* JADX INFO: renamed from: p */
        public final void m40422p(long j10) {
            this.sequenceNumber = j10;
        }

        /* JADX INFO: renamed from: q */
        public final void m40423q(boolean z10) {
            this.zombie = z10;
        }

        @Nullable
        /* JADX INFO: renamed from: r */
        public final d m40424r() {
            C10137f c10137f = this.f38058j;
            if (C9059q.f34475b && !Thread.holdsLock(c10137f)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c10137f);
            }
            if (!this.readable) {
                return null;
            }
            if (!this.f38058j.civilizedFileSystem && (this.currentEditor != null || this.zombie)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.lengths.clone();
            int i10 = 0;
            try {
                int valueCount = this.f38058j.getValueCount();
                for (int i11 = 0; i11 < valueCount; i11++) {
                    arrayList.add(m40417k(i11));
                }
                return new d(this.f38058j, this.key, this.sequenceNumber, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    C9056n.m36998f((InterfaceC4737l0) obj);
                }
                try {
                    this.f38058j.m40386Y(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: s */
        public final void m40425s(@NotNull InterfaceC4724f writer) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            for (long j10 : this.lengths) {
                writer.writeByte(32).mo22360A1(j10);
            }
        }
    }

    /* JADX INFO: renamed from: pv.f$d */
    @Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0018\u00010\rR\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m29992d2 = {"Lpv/f$d;", "Ljava/io/Closeable;", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "sequenceNumber", BuildConfig.FLAVOR, "Lew/l0;", "sources", BuildConfig.FLAVOR, "lengths", "<init>", "(Lpv/f;Ljava/lang/String;JLjava/util/List;[J)V", "Lpv/f$b;", "Lpv/f;", "a", "()Lpv/f$b;", BuildConfig.FLAVOR, "index", "b", "(I)Lew/l0;", BuildConfig.FLAVOR, "close", "()V", "Ljava/lang/String;", "J", "c", "Ljava/util/List;", "d", "[J", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class d implements Closeable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long sequenceNumber;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC4737l0> sources;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final long[] lengths;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C10137f f38066e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull C10137f c10137f, String key, @NotNull long j10, @NotNull List<? extends InterfaceC4737l0> sources, long[] lengths) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(lengths, "lengths");
            this.f38066e = c10137f;
            this.key = key;
            this.sequenceNumber = j10;
            this.sources = sources;
            this.lengths = lengths;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final b m40426a() {
            return this.f38066e.m40393p(this.key, this.sequenceNumber);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final InterfaceC4737l0 m40427b(int index) {
            return this.sources.get(index);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<InterfaceC4737l0> it = this.sources.iterator();
            while (it.hasNext()) {
                C9056n.m36998f(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: pv.f$e */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"pv/f$e", "Lqv/a;", BuildConfig.FLAVOR, "f", "()J", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e extends AbstractC10554a {
        public e(String str) {
            super(str, false, 2, null);
        }

        @Override // p401qv.AbstractC10554a
        /* JADX INFO: renamed from: f */
        public long mo40428f() {
            C10137f c10137f = C10137f.this;
            synchronized (c10137f) {
                if (!c10137f.initialized || c10137f.getClosed()) {
                    return -1L;
                }
                try {
                    c10137f.m40388c0();
                } catch (IOException unused) {
                    c10137f.mostRecentTrimFailed = true;
                }
                try {
                    if (c10137f.m40379E()) {
                        c10137f.m40384Q();
                        c10137f.redundantOpCount = 0;
                    }
                } catch (IOException unused2) {
                    c10137f.mostRecentRebuildFailed = true;
                    InterfaceC4724f interfaceC4724f = c10137f.journalWriter;
                    if (interfaceC4724f != null) {
                        C9056n.m36998f(interfaceC4724f);
                    }
                    c10137f.journalWriter = C4751v.m22555b(C4751v.m22554a());
                }
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: pv.f$f */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"pv/f$f", "Lew/l;", "Lew/b0;", "file", BuildConfig.FLAVOR, "mustCreate", "Lew/j0;", "u", "(Lew/b0;Z)Lew/j0;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class f extends AbstractC4736l {
        public f(AbstractC4734k abstractC4734k) {
            super(abstractC4734k);
        }

        @Override // p115ew.AbstractC4736l, p115ew.AbstractC4734k
        /* JADX INFO: renamed from: u */
        public InterfaceC4733j0 mo22518u(C4717b0 file, boolean mustCreate) {
            Intrinsics.checkNotNullParameter(file, "file");
            C4717b0 c4717b0M22313k = file.m22313k();
            if (c4717b0M22313k != null) {
                m22507d(c4717b0M22313k);
            }
            return super.mo22518u(file, mustCreate);
        }
    }

    public C10137f(@NotNull AbstractC4734k fileSystem, @NotNull C4717b0 directory, int i10, int i11, long j10, @NotNull C10557d taskRunner) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.directory = directory;
        this.appVersion = i10;
        this.valueCount = i11;
        this.fileSystem = new f(fileSystem);
        this.maxSize = j10;
        this.lruEntries = new LinkedHashMap<>(0, 0.75f, true);
        this.cleanupQueue = taskRunner.m41783k();
        this.cleanupTask = new e(C9059q.f34476c + " Cache");
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = directory.m22316p(f38020w);
        this.journalFileTmp = directory.m22316p(f38021x);
        this.journalFileBackup = directory.m22316p(f38022y);
    }

    /* JADX INFO: renamed from: K */
    public static final Unit m40367K(C10137f c10137f, IOException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C9059q.f34475b || Thread.holdsLock(c10137f)) {
            c10137f.hasJournalErrors = true;
            return Unit.f28062a;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c10137f);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ b m40377r(C10137f c10137f, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = f38013B;
        }
        return c10137f.m40393p(str, j10);
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m40378A() {
        try {
            if (C9059q.f34475b && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
            if (this.initialized) {
                return;
            }
            if (this.fileSystem.m22512m(this.journalFileBackup)) {
                if (this.fileSystem.m22512m(this.journalFile)) {
                    this.fileSystem.m22510h(this.journalFileBackup);
                } else {
                    this.fileSystem.mo22506c(this.journalFileBackup, this.journalFile);
                }
            }
            this.civilizedFileSystem = C9056n.m37016x(this.fileSystem, this.journalFileBackup);
            if (this.fileSystem.m22512m(this.journalFile)) {
                try {
                    m40382N();
                    m40381L();
                    this.initialized = true;
                    return;
                } catch (IOException e10) {
                    C9733c.INSTANCE.m39027e().mo39007m("DiskLruCache " + this.directory + " is corrupt: " + e10.getMessage() + ", removing", 5, e10);
                    try {
                        m40392o();
                        this.closed = false;
                        m40384Q();
                        this.initialized = true;
                    } catch (Throwable th2) {
                        this.closed = false;
                        throw th2;
                    }
                }
            }
            m40384Q();
            this.initialized = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: E */
    public final boolean m40379E() {
        int i10 = this.redundantOpCount;
        return i10 >= 2000 && i10 >= this.lruEntries.size();
    }

    /* JADX INFO: renamed from: I */
    public final InterfaceC4724f m40380I() {
        return C4751v.m22555b(new C10139h(this.fileSystem.m22504a(this.journalFile), new Function1() { // from class: pv.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10137f.m40367K(this.f38011a, (IOException) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: L */
    public final void m40381L() {
        C9056n.m37001i(this.fileSystem, this.journalFileTmp);
        Iterator<c> it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            c cVar = next;
            int i10 = 0;
            if (cVar.getCurrentEditor() == null) {
                int i11 = this.valueCount;
                while (i10 < i11) {
                    this.size += cVar.getLengths()[i10];
                    i10++;
                }
            } else {
                cVar.m40418l(null);
                int i12 = this.valueCount;
                while (i10 < i12) {
                    C9056n.m37001i(this.fileSystem, cVar.m40407a().get(i10));
                    C9056n.m37001i(this.fileSystem, cVar.m40409c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX INFO: renamed from: N */
    public final void m40382N() throws Throwable {
        InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(this.fileSystem.mo22519w(this.journalFile));
        try {
            String strMo22388b1 = interfaceC4726gM22556c.mo22388b1();
            String strMo22388b2 = interfaceC4726gM22556c.mo22388b1();
            String strMo22388b3 = interfaceC4726gM22556c.mo22388b1();
            String strMo22388b4 = interfaceC4726gM22556c.mo22388b1();
            String strMo22388b5 = interfaceC4726gM22556c.mo22388b1();
            if (!Intrinsics.m30301c(f38023z, strMo22388b1) || !Intrinsics.m30301c(f38012A, strMo22388b2) || !Intrinsics.m30301c(String.valueOf(this.appVersion), strMo22388b3) || !Intrinsics.m30301c(String.valueOf(this.valueCount), strMo22388b4) || strMo22388b5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strMo22388b1 + ", " + strMo22388b2 + ", " + strMo22388b4 + ", " + strMo22388b5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    m40383O(interfaceC4726gM22556c.mo22388b1());
                    i10++;
                } catch (EOFException unused) {
                    this.redundantOpCount = i10 - this.lruEntries.size();
                    if (interfaceC4726gM22556c.mo22391c2()) {
                        InterfaceC4724f interfaceC4724f = this.journalWriter;
                        if (interfaceC4724f != null) {
                            C9056n.m36998f(interfaceC4724f);
                        }
                        this.journalWriter = m40380I();
                    } else {
                        m40384Q();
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

    /* JADX INFO: renamed from: O */
    public final void m40383O(String line) throws IOException {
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
            String str = f38017F;
            if (iM0 == str.length() && C7318x.m30637T(line, str, false, 2, null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = line.substring(i10, iM1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        c cVar = this.lruEntries.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            this.lruEntries.put(strSubstring, cVar);
        }
        if (iM1 != -1) {
            String str2 = f38015D;
            if (iM0 == str2.length() && C7318x.m30637T(line, str2, false, 2, null)) {
                String strSubstring2 = line.substring(iM1 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                List<String> listN0 = StringsKt.m30463N0(strSubstring2, new char[]{' '}, false, 0, 6, null);
                cVar.m40421o(true);
                cVar.m40418l(null);
                cVar.m40419m(listN0);
                return;
            }
        }
        if (iM1 == -1) {
            String str3 = f38016E;
            if (iM0 == str3.length() && C7318x.m30637T(line, str3, false, 2, null)) {
                cVar.m40418l(new b(this, cVar));
                return;
            }
        }
        if (iM1 == -1) {
            String str4 = f38018G;
            if (iM0 == str4.length() && C7318x.m30637T(line, str4, false, 2, null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + line);
    }

    /* JADX INFO: renamed from: Q */
    public final synchronized void m40384Q() {
        Throwable th2;
        try {
            InterfaceC4724f interfaceC4724f = this.journalWriter;
            if (interfaceC4724f != null) {
                interfaceC4724f.close();
            }
            InterfaceC4724f interfaceC4724fM22555b = C4751v.m22555b(this.fileSystem.mo22518u(this.journalFileTmp, false));
            try {
                interfaceC4724fM22555b.mo22363D0(f38023z).writeByte(10);
                interfaceC4724fM22555b.mo22363D0(f38012A).writeByte(10);
                interfaceC4724fM22555b.mo22360A1(this.appVersion).writeByte(10);
                interfaceC4724fM22555b.mo22360A1(this.valueCount).writeByte(10);
                interfaceC4724fM22555b.writeByte(10);
                for (c cVar : this.lruEntries.values()) {
                    Intrinsics.checkNotNullExpressionValue(cVar, "next(...)");
                    c cVar2 = cVar;
                    if (cVar2.getCurrentEditor() != null) {
                        interfaceC4724fM22555b.mo22363D0(f38016E).writeByte(32);
                        interfaceC4724fM22555b.mo22363D0(cVar2.getKey());
                        interfaceC4724fM22555b.writeByte(10);
                    } else {
                        interfaceC4724fM22555b.mo22363D0(f38015D).writeByte(32);
                        interfaceC4724fM22555b.mo22363D0(cVar2.getKey());
                        cVar2.m40425s(interfaceC4724fM22555b);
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
                C9056n.m37001i(this.fileSystem, this.journalFileBackup);
            } else {
                this.fileSystem.mo22506c(this.journalFileTmp, this.journalFile);
            }
            InterfaceC4724f interfaceC4724f2 = this.journalWriter;
            if (interfaceC4724f2 != null) {
                C9056n.m36998f(interfaceC4724f2);
            }
            this.journalWriter = m40380I();
            this.hasJournalErrors = false;
            this.mostRecentRebuildFailed = false;
        } catch (Throwable th6) {
            throw th6;
        }
    }

    /* JADX INFO: renamed from: T */
    public final synchronized boolean m40385T(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m40378A();
        m40390m();
        m40389d0(key);
        c cVar = this.lruEntries.get(key);
        if (cVar == null) {
            return false;
        }
        boolean zM40386Y = m40386Y(cVar);
        if (zM40386Y && this.size <= this.maxSize) {
            this.mostRecentTrimFailed = false;
        }
        return zM40386Y;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m40386Y(@NotNull c entry) {
        InterfaceC4724f interfaceC4724f;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.civilizedFileSystem) {
            if (entry.getLockingSourceCount() > 0 && (interfaceC4724f = this.journalWriter) != null) {
                interfaceC4724f.mo22363D0(f38016E);
                interfaceC4724f.writeByte(32);
                interfaceC4724f.mo22363D0(entry.getKey());
                interfaceC4724f.writeByte(10);
                interfaceC4724f.flush();
            }
            if (entry.getLockingSourceCount() > 0 || entry.getCurrentEditor() != null) {
                entry.m40423q(true);
                return true;
            }
        }
        b currentEditor = entry.getCurrentEditor();
        if (currentEditor != null) {
            currentEditor.m40403d();
        }
        int i10 = this.valueCount;
        for (int i11 = 0; i11 < i10; i11++) {
            C9056n.m37001i(this.fileSystem, entry.m40407a().get(i11));
            this.size -= entry.getLengths()[i11];
            entry.getLengths()[i11] = 0;
        }
        this.redundantOpCount++;
        InterfaceC4724f interfaceC4724f2 = this.journalWriter;
        if (interfaceC4724f2 != null) {
            interfaceC4724f2.mo22363D0(f38017F);
            interfaceC4724f2.writeByte(32);
            interfaceC4724f2.mo22363D0(entry.getKey());
            interfaceC4724f2.writeByte(10);
        }
        this.lruEntries.remove(entry.getKey());
        if (m40379E()) {
            C10556c.m41757m(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m40387b0() {
        for (c cVar : this.lruEntries.values()) {
            Intrinsics.checkNotNullExpressionValue(cVar, "next(...)");
            c cVar2 = cVar;
            if (!cVar2.getZombie()) {
                m40386Y(cVar2);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m40388c0() {
        while (this.size > this.maxSize) {
            if (!m40387b0()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b currentEditor;
        try {
            if (this.initialized && !this.closed) {
                Collection<c> collectionValues = this.lruEntries.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                for (c cVar : (c[]) collectionValues.toArray(new c[0])) {
                    Intrinsics.checkNotNull(cVar);
                    if (cVar.getCurrentEditor() != null && (currentEditor = cVar.getCurrentEditor()) != null) {
                        currentEditor.m40403d();
                    }
                }
                m40388c0();
                InterfaceC4724f interfaceC4724f = this.journalWriter;
                if (interfaceC4724f != null) {
                    C9056n.m36998f(interfaceC4724f);
                }
                this.journalWriter = null;
                this.closed = true;
                return;
            }
            this.closed = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m40389d0(String key) {
        if (f38014C.m30443f(key)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + key + '\"').toString());
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.initialized) {
            m40390m();
            m40388c0();
            InterfaceC4724f interfaceC4724f = this.journalWriter;
            Intrinsics.checkNotNull(interfaceC4724f);
            interfaceC4724f.flush();
        }
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m40390m() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m40391n(@NotNull b editor, boolean success) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        c entry = editor.getEntry();
        if (!Intrinsics.m30301c(entry.getCurrentEditor(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (success && !entry.getReadable()) {
            int i10 = this.valueCount;
            for (int i11 = 0; i11 < i10; i11++) {
                boolean[] written = editor.getWritten();
                Intrinsics.checkNotNull(written);
                if (!written[i11]) {
                    editor.m40401b();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!this.fileSystem.m22512m(entry.m40409c().get(i11))) {
                    editor.m40401b();
                    return;
                }
            }
        }
        int i12 = this.valueCount;
        for (int i13 = 0; i13 < i12; i13++) {
            C4717b0 c4717b0 = entry.m40409c().get(i13);
            if (!success || entry.getZombie()) {
                C9056n.m37001i(this.fileSystem, c4717b0);
            } else if (this.fileSystem.m22512m(c4717b0)) {
                C4717b0 c4717b1 = entry.m40407a().get(i13);
                this.fileSystem.mo22506c(c4717b0, c4717b1);
                long j10 = entry.getLengths()[i13];
                Long size = this.fileSystem.m22514o(c4717b1).getSize();
                long jLongValue = size != null ? size.longValue() : 0L;
                entry.getLengths()[i13] = jLongValue;
                this.size = (this.size - j10) + jLongValue;
            }
        }
        entry.m40418l(null);
        if (entry.getZombie()) {
            m40386Y(entry);
            return;
        }
        this.redundantOpCount++;
        InterfaceC4724f interfaceC4724f = this.journalWriter;
        Intrinsics.checkNotNull(interfaceC4724f);
        if (entry.getReadable() || success) {
            entry.m40421o(true);
            interfaceC4724f.mo22363D0(f38015D).writeByte(32);
            interfaceC4724f.mo22363D0(entry.getKey());
            entry.m40425s(interfaceC4724f);
            interfaceC4724f.writeByte(10);
            if (success) {
                long j11 = this.nextSequenceNumber;
                this.nextSequenceNumber = 1 + j11;
                entry.m40422p(j11);
            }
        } else {
            this.lruEntries.remove(entry.getKey());
            interfaceC4724f.mo22363D0(f38017F).writeByte(32);
            interfaceC4724f.mo22363D0(entry.getKey());
            interfaceC4724f.writeByte(10);
        }
        interfaceC4724f.flush();
        if (this.size > this.maxSize || m40379E()) {
            C10556c.m41757m(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m40392o() throws IOException {
        close();
        C9056n.m37000h(this.fileSystem, this.directory);
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public final synchronized b m40393p(@NotNull String key, long expectedSequenceNumber) {
        Intrinsics.checkNotNullParameter(key, "key");
        m40378A();
        m40390m();
        m40389d0(key);
        c cVar = this.lruEntries.get(key);
        if (expectedSequenceNumber != f38013B && (cVar == null || cVar.getSequenceNumber() != expectedSequenceNumber)) {
            return null;
        }
        if ((cVar != null ? cVar.getCurrentEditor() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.getLockingSourceCount() != 0) {
            return null;
        }
        if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
            InterfaceC4724f interfaceC4724f = this.journalWriter;
            Intrinsics.checkNotNull(interfaceC4724f);
            interfaceC4724f.mo22363D0(f38016E).writeByte(32).mo22363D0(key).writeByte(10);
            interfaceC4724f.flush();
            if (this.hasJournalErrors) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, key);
                this.lruEntries.put(key, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.m40418l(bVar);
            return bVar;
        }
        C10556c.m41757m(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public final synchronized d m40394s(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m40378A();
        m40390m();
        m40389d0(key);
        c cVar = this.lruEntries.get(key);
        if (cVar == null) {
            return null;
        }
        d dVarM40424r = cVar.m40424r();
        if (dVarM40424r == null) {
            return null;
        }
        this.redundantOpCount++;
        InterfaceC4724f interfaceC4724f = this.journalWriter;
        Intrinsics.checkNotNull(interfaceC4724f);
        interfaceC4724f.mo22363D0(f38018G).writeByte(32).mo22363D0(key).writeByte(10);
        if (m40379E()) {
            C10556c.m41757m(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
        return dVarM40424r;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final C4717b0 getDirectory() {
        return this.directory;
    }

    @NotNull
    /* JADX INFO: renamed from: y, reason: from getter */
    public final AbstractC4734k getFileSystem() {
        return this.fileSystem;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final int getValueCount() {
        return this.valueCount;
    }
}
