package p326o6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p115ew.C4728h;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: o6.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0003\u001a\u000f\u0012B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006\""}, m29992d2 = {"Lo6/f;", "Lo6/a;", BuildConfig.FLAVOR, "maxSize", "Lew/b0;", "directory", "Lew/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "cleanupCoroutineContext", "<init>", "(JLew/b0;Lew/k;Lkotlin/coroutines/CoroutineContext;)V", BuildConfig.FLAVOR, "key", "Lo6/a$c;", "b", "(Ljava/lang/String;)Lo6/a$c;", "Lo6/a$b;", "a", "(Ljava/lang/String;)Lo6/a$b;", "e", "(Ljava/lang/String;)Ljava/lang/String;", "J", "d", "()J", "Lew/b0;", "c", "()Lew/b0;", "Lew/k;", "getFileSystem", "()Lew/k;", "Lo6/d;", "Lo6/d;", "cache", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9098f implements InterfaceC9093a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long maxSize;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 directory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4734k fileSystem;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C9096d cache;

    /* JADX INFO: renamed from: o6.f$b */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m29992d2 = {"Lo6/f$b;", "Lo6/a$b;", "Lo6/d$b;", "Lo6/d;", "editor", "<init>", "(Lo6/d$b;)V", "Lo6/f$c;", "c", "()Lo6/f$c;", BuildConfig.FLAVOR, "a", "()V", "Lo6/d$b;", "Lew/b0;", "getMetadata", "()Lew/b0;", "metadata", "getData", "data", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC9093a.b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C9096d.b editor;

        public b(@NotNull C9096d.b bVar) {
            this.editor = bVar;
        }

        @Override // p326o6.InterfaceC9093a.b
        /* JADX INFO: renamed from: a */
        public void mo37210a() {
            this.editor.m37247a();
        }

        @Override // p326o6.InterfaceC9093a.b
        @Nullable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c mo37211b() {
            C9096d.d dVarM37249c = this.editor.m37249c();
            if (dVarM37249c != null) {
                return new c(dVarM37249c);
            }
            return null;
        }

        @Override // p326o6.InterfaceC9093a.b
        @NotNull
        public C4717b0 getData() {
            return this.editor.m37252f(1);
        }

        @Override // p326o6.InterfaceC9093a.b
        @NotNull
        public C4717b0 getMetadata() {
            return this.editor.m37252f(0);
        }
    }

    /* JADX INFO: renamed from: o6.f$c */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m29992d2 = {"Lo6/f$c;", "Lo6/a$c;", "Lo6/d$d;", "Lo6/d;", "snapshot", "<init>", "(Lo6/d$d;)V", BuildConfig.FLAVOR, "close", "()V", "Lo6/f$b;", "a", "()Lo6/f$b;", "Lo6/d$d;", "Lew/b0;", "getMetadata", "()Lew/b0;", "metadata", "getData", "data", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC9093a.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C9096d.d snapshot;

        public c(@NotNull C9096d.d dVar) {
            this.snapshot = dVar;
        }

        @Override // p326o6.InterfaceC9093a.c
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b mo37212v2() {
            C9096d.b bVarM37270a = this.snapshot.m37270a();
            if (bVarM37270a != null) {
                return new b(bVarM37270a);
            }
            return null;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.snapshot.close();
        }

        @Override // p326o6.InterfaceC9093a.c
        @NotNull
        public C4717b0 getData() {
            return this.snapshot.m37271b(1);
        }

        @Override // p326o6.InterfaceC9093a.c
        @NotNull
        public C4717b0 getMetadata() {
            return this.snapshot.m37271b(0);
        }
    }

    public C9098f(long j10, @NotNull C4717b0 c4717b0, @NotNull AbstractC4734k abstractC4734k, @NotNull CoroutineContext coroutineContext) {
        this.maxSize = j10;
        this.directory = c4717b0;
        this.fileSystem = abstractC4734k;
        this.cache = new C9096d(getFileSystem(), getDirectory(), coroutineContext, getMaxSize(), 3, 2);
    }

    @Override // p326o6.InterfaceC9093a
    @Nullable
    /* JADX INFO: renamed from: a */
    public InterfaceC9093a.b mo37205a(@NotNull String key) {
        C9096d.b bVarM37246z = this.cache.m37246z(m37274e(key));
        if (bVarM37246z != null) {
            return new b(bVarM37246z);
        }
        return null;
    }

    @Override // p326o6.InterfaceC9093a
    @Nullable
    /* JADX INFO: renamed from: b */
    public InterfaceC9093a.c mo37206b(@NotNull String key) {
        C9096d.d dVarM37230A = this.cache.m37230A(m37274e(key));
        if (dVarM37230A != null) {
            return new c(dVarM37230A);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public C4717b0 getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public long getMaxSize() {
        return this.maxSize;
    }

    /* JADX INFO: renamed from: e */
    public final String m37274e(String str) {
        return C4728h.INSTANCE.m22478d(str).m22449H().mo22467r();
    }

    @Override // p326o6.InterfaceC9093a
    @NotNull
    public AbstractC4734k getFileSystem() {
        return this.fileSystem;
    }
}
