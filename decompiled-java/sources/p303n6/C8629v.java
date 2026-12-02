package p303n6;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p124f7.C4958h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.v */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u00060\u001aj\u0002`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m29992d2 = {"Ln6/v;", "Ln6/s;", "Lew/g;", Payload.SOURCE, "Lew/k;", "fileSystem", "Ln6/s$a;", "metadata", "<init>", "(Lew/g;Lew/k;Ln6/s$a;)V", BuildConfig.FLAVOR, "a", "()V", "l3", "()Lew/g;", "Lew/b0;", "b3", "()Lew/b0;", "close", "Lew/k;", "getFileSystem", "()Lew/k;", "b", "Ln6/s$a;", "getMetadata", "()Ln6/s$a;", BuildConfig.FLAVOR, "Lkotlinx/atomicfu/locks/SynchronizedObject;", "c", "Ljava/lang/Object;", "lock", BuildConfig.FLAVOR, "d", "Z", "isClosed", "e", "Lew/g;", "f", "Lew/b0;", "file", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8629v implements InterfaceC8626s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4734k fileSystem;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC8626s.a metadata;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isClosed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4726g source;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public C4717b0 file;

    public C8629v(@NotNull InterfaceC4726g interfaceC4726g, @NotNull AbstractC4734k abstractC4734k, @Nullable InterfaceC8626s.a aVar) {
        this.fileSystem = abstractC4734k;
        this.metadata = aVar;
        this.source = interfaceC4726g;
    }

    /* JADX INFO: renamed from: a */
    private final void m35552a() {
        if (this.isClosed) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // p303n6.InterfaceC8626s
    @Nullable
    /* JADX INFO: renamed from: b3 */
    public C4717b0 mo35543b3() {
        C4717b0 c4717b0;
        synchronized (this.lock) {
            m35552a();
            c4717b0 = this.file;
        }
        return c4717b0;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                this.isClosed = true;
                InterfaceC4726g interfaceC4726g = this.source;
                if (interfaceC4726g != null) {
                    C4958h0.m23743h(interfaceC4726g);
                }
                C4717b0 c4717b0 = this.file;
                if (c4717b0 != null) {
                    getFileSystem().m22510h(c4717b0);
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p303n6.InterfaceC8626s
    @NotNull
    public AbstractC4734k getFileSystem() {
        return this.fileSystem;
    }

    @Override // p303n6.InterfaceC8626s
    @Nullable
    public InterfaceC8626s.a getMetadata() {
        return this.metadata;
    }

    @Override // p303n6.InterfaceC8626s
    @NotNull
    /* JADX INFO: renamed from: l3 */
    public InterfaceC4726g mo35545l3() {
        synchronized (this.lock) {
            m35552a();
            InterfaceC4726g interfaceC4726g = this.source;
            if (interfaceC4726g != null) {
                return interfaceC4726g;
            }
            AbstractC4734k fileSystem = getFileSystem();
            C4717b0 c4717b0 = this.file;
            Intrinsics.checkNotNull(c4717b0);
            InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(fileSystem.mo22519w(c4717b0));
            this.source = interfaceC4726gM22556c;
            return interfaceC4726gM22556c;
        }
    }
}
