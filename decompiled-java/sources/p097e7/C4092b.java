package p097e7;

import android.graphics.drawable.Drawable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import p265l6.C7471v;
import p265l6.InterfaceC7463n;
import p303n6.EnumC8613f;
import p584y6.ErrorResult;
import p584y6.InterfaceC13152k;
import p584y6.SuccessResult;
import p614z6.EnumC13736f;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: e7.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\rB-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Le7/b;", "Le7/d;", "Le7/e;", "target", "Ly6/k;", "result", BuildConfig.FLAVOR, "durationMillis", BuildConfig.FLAVOR, "preferExactIntrinsicSize", "<init>", "(Le7/e;Ly6/k;IZ)V", BuildConfig.FLAVOR, "a", "()V", "Le7/e;", "b", "Ly6/k;", "c", "I", "getDurationMillis", "()I", "d", "Z", "getPreferExactIntrinsicSize", "()Z", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4092b implements InterfaceC4094d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4095e target;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13152k result;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int durationMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean preferExactIntrinsicSize;

    public C4092b(@NotNull InterfaceC4095e interfaceC4095e, @NotNull InterfaceC13152k interfaceC13152k, int i10, boolean z10) {
        this.target = interfaceC4095e;
        this.result = interfaceC13152k;
        this.durationMillis = i10;
        this.preferExactIntrinsicSize = z10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // p097e7.InterfaceC4094d
    /* JADX INFO: renamed from: a */
    public void mo20458a() {
        Drawable drawableMo8149d = this.target.mo8149d();
        InterfaceC7463n image = this.result.getImage();
        Drawable drawableM31143a = image != null ? C7471v.m31143a(image, this.target.getView().getResources()) : null;
        EnumC13736f scale = this.result.getRequest().getScale();
        int i10 = this.durationMillis;
        InterfaceC13152k interfaceC13152k = this.result;
        C4091a c4091a = new C4091a(drawableMo8149d, drawableM31143a, scale, i10, ((interfaceC13152k instanceof SuccessResult) && ((SuccessResult) interfaceC13152k).getIsPlaceholderCached()) ? false : true, this.preferExactIntrinsicSize);
        InterfaceC13152k interfaceC13152k2 = this.result;
        if (interfaceC13152k2 instanceof SuccessResult) {
            this.target.mo5443a(C7471v.m31145c(c4091a));
        } else {
            if (!(interfaceC13152k2 instanceof ErrorResult)) {
                throw new C13944l();
            }
            this.target.mo5445c(C7471v.m31145c(c4091a));
        }
    }

    /* JADX INFO: renamed from: e7.b$a */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Le7/b$a;", "Le7/d$a;", BuildConfig.FLAVOR, "durationMillis", BuildConfig.FLAVOR, "preferExactIntrinsicSize", "<init>", "(IZ)V", "Le7/e;", "target", "Ly6/k;", "result", "Le7/d;", "a", "(Le7/e;Ly6/k;)Le7/d;", "c", "I", "getDurationMillis", "()I", "d", "Z", "getPreferExactIntrinsicSize", "()Z", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC4094d.a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int durationMillis;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean preferExactIntrinsicSize;

        public a(int i10, boolean z10) {
            this.durationMillis = i10;
            this.preferExactIntrinsicSize = z10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }

        @Override // p097e7.InterfaceC4094d.a
        @NotNull
        /* JADX INFO: renamed from: a */
        public InterfaceC4094d mo20459a(@NotNull InterfaceC4095e target, @NotNull InterfaceC13152k result) {
            if ((result instanceof SuccessResult) && ((SuccessResult) result).getDataSource() != EnumC8613f.MEMORY_CACHE) {
                return new C4092b(target, result, this.durationMillis, this.preferExactIntrinsicSize);
            }
            return InterfaceC4094d.a.f17097b.mo20459a(target, result);
        }

        public /* synthetic */ a(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? MlKitException.CODE_SCANNER_UNAVAILABLE : i10, (i11 & 2) != 0 ? false : z10);
        }
    }
}
