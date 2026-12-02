package p097e7;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p584y6.ErrorResult;
import p584y6.InterfaceC13152k;
import p584y6.SuccessResult;
import p634zt.C13944l;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: e7.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Le7/c;", "Le7/d;", "Le7/e;", "target", "Ly6/k;", "result", "<init>", "(Le7/e;Ly6/k;)V", BuildConfig.FLAVOR, "a", "()V", "Le7/e;", "b", "Ly6/k;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4093c implements InterfaceC4094d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4095e target;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13152k result;

    /* JADX INFO: renamed from: e7.c$a */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Le7/c$a;", "Le7/d$a;", "<init>", "()V", "Le7/e;", "target", "Ly6/k;", "result", "Le7/d;", "a", "(Le7/e;Ly6/k;)Le7/d;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC4094d.a {
        @Override // p097e7.InterfaceC4094d.a
        @NotNull
        /* JADX INFO: renamed from: a */
        public InterfaceC4094d mo20459a(@NotNull InterfaceC4095e target, @NotNull InterfaceC13152k result) {
            return new C4093c(target, result);
        }
    }

    public C4093c(@NotNull InterfaceC4095e interfaceC4095e, @NotNull InterfaceC13152k interfaceC13152k) {
        this.target = interfaceC4095e;
        this.result = interfaceC13152k;
    }

    @Override // p097e7.InterfaceC4094d
    /* JADX INFO: renamed from: a */
    public void mo20458a() {
        InterfaceC13152k interfaceC13152k = this.result;
        if (interfaceC13152k instanceof SuccessResult) {
            this.target.mo5443a(((SuccessResult) interfaceC13152k).getImage());
        } else {
            if (!(interfaceC13152k instanceof ErrorResult)) {
                throw new C13944l();
            }
            this.target.mo5445c(((ErrorResult) interfaceC13152k).getImage());
        }
    }
}
