package p638kotlin.ranges;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p544wu.InterfaceC12705b;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.ranges.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00182\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u0019B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, m29992d2 = {"Lkotlin/ranges/c;", "Lkotlin/ranges/b;", "Lwu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "start", "endInclusive", "<init>", "(JJ)V", BuildConfig.FLAVOR, "isEmpty", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "h", "()Ljava/lang/Long;", "g", "e", "a", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7284c extends C7283b implements InterfaceC12705b<Long> {

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final C7284c f28189f = new C7284c(1, 0);

    public C7284c(long j10, long j11) {
        super(j10, j11, 1L);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof C7284c)) {
            return false;
        }
        if (isEmpty() && ((C7284c) other).isEmpty()) {
            return true;
        }
        C7284c c7284c = (C7284c) other;
        return getFirst() == c7284c.getFirst() && getLast() == c7284c.getLast();
    }

    @Override // p544wu.InterfaceC12705b
    @NotNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Long mo30393c() {
        return Long.valueOf(getLast());
    }

    @Override // p544wu.InterfaceC12705b
    @NotNull
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Long mo30392b() {
        return Long.valueOf(getFirst());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (getFirst() ^ (getFirst() >>> 32))) + (getLast() ^ (getLast() >>> 32)));
    }

    @Override // p544wu.InterfaceC12705b
    public boolean isEmpty() {
        return getFirst() > getLast();
    }

    @NotNull
    public String toString() {
        return getFirst() + ".." + getLast();
    }
}
