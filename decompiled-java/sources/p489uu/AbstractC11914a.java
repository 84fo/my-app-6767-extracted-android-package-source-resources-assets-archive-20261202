package p489uu;

import com.github.luben.zstd.BuildConfig;
import java.util.Random;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: uu.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Luu/a;", "Luu/d;", "<init>", "()V", BuildConfig.FLAVOR, "bitCount", "b", "(I)I", "f", "()I", "until", "g", BuildConfig.FLAVOR, "c", "()D", "Ljava/util/Random;", "i", "()Ljava/util/Random;", "impl", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC11914a extends AbstractC11917d {
    @Override // p489uu.AbstractC11917d
    /* JADX INFO: renamed from: b */
    public int mo46086b(int bitCount) {
        return C11918e.m46102f(mo46090i().nextInt(), bitCount);
    }

    @Override // p489uu.AbstractC11917d
    /* JADX INFO: renamed from: c */
    public double mo46087c() {
        return mo46090i().nextDouble();
    }

    @Override // p489uu.AbstractC11917d
    /* JADX INFO: renamed from: f */
    public int mo46088f() {
        return mo46090i().nextInt();
    }

    @Override // p489uu.AbstractC11917d
    /* JADX INFO: renamed from: g */
    public int mo46089g(int until) {
        return mo46090i().nextInt(until);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public abstract Random mo46090i();
}
