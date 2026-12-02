package gu;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.InterfaceC7261i;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gu.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b!\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lgu/m;", "Lgu/d;", "Lkotlin/jvm/internal/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "arity", "Leu/b;", "completion", "<init>", "(ILeu/b;)V", "(I)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "I", "getArity", "()I", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC6016m extends AbstractC6007d implements InterfaceC7261i<Object> {
    private final int arity;

    public AbstractC6016m(int i10, @Nullable InterfaceC4681b<Object> interfaceC4681b) {
        super(interfaceC4681b);
        this.arity = i10;
    }

    @Override // p638kotlin.jvm.internal.InterfaceC7261i
    public int getArity() {
        return this.arity;
    }

    @Override // gu.AbstractC6004a
    @NotNull
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strM30330i = C7252d0.m30330i(this);
        Intrinsics.checkNotNullExpressionValue(strM30330i, "renderLambdaToString(...)");
        return strM30330i;
    }

    public AbstractC6016m(int i10) {
        this(i10, null);
    }
}
