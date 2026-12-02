package p317nv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p349ou.C9807a;
import p575xu.InterfaceC12969c;
import p605yu.C13419m;
import p605yu.C13422p;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nv.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000b\u001a\u00020\u0003\"\b\b\u0001\u0010\n*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010\n*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u0006\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lnv/f;", BuildConfig.FLAVOR, "K", "Lnv/g;", "Lxu/c;", "key", "value", "next", "<init>", "(Lxu/c;Ljava/lang/Object;Lnv/g;)V", "T", "b", "(Lxu/c;Ljava/lang/Object;)Lnv/g;", "a", "(Lxu/c;)Ljava/lang/Object;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lxu/c;", "Ljava/lang/Object;", "c", "Lnv/g;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9048f<K> extends AbstractC9049g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC12969c<K> key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final K value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC9049g next;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9048f(@NotNull InterfaceC12969c<K> key, @NotNull K value, @NotNull AbstractC9049g next) {
        super(null);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(next, "next");
        this.key = key;
        this.value = value;
        this.next = next;
    }

    /* JADX INFO: renamed from: e */
    public static final C9048f m36941e(C9048f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC9049g abstractC9049g = it.next;
        if (abstractC9049g instanceof C9048f) {
            return (C9048f) abstractC9049g;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final CharSequence m36942f(C9048f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(it.key);
        sb2.append('=');
        sb2.append(it.value);
        return sb2.toString();
    }

    @Override // p317nv.AbstractC9049g
    @Nullable
    /* JADX INFO: renamed from: a */
    public <T> T mo36933a(@NotNull InterfaceC12969c<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.m30301c(key, this.key) ? (T) C9807a.m39206a(key).cast(this.value) : (T) this.next.mo36933a(key);
    }

    @Override // p317nv.AbstractC9049g
    @NotNull
    /* JADX INFO: renamed from: b */
    public <T> AbstractC9049g mo36934b(@NotNull InterfaceC12969c<T> key, @Nullable T value) {
        AbstractC9049g c9048f;
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.m30301c(key, this.key)) {
            c9048f = this.next;
        } else {
            AbstractC9049g abstractC9049gMo36934b = this.next.mo36934b(key, null);
            c9048f = abstractC9049gMo36934b == this.next ? this : new C9048f(this.key, this.value, abstractC9049gMo36934b);
        }
        return value != null ? new C9048f(key, value, c9048f) : c9048f;
    }

    @NotNull
    public String toString() {
        return CollectionsKt.m30042m0(CollectionsKt.m30054y0(C13422p.m51132z(C13419m.m51113h(this, new Function1() { // from class: nv.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9048f.m36941e((C9048f) obj);
            }
        }))), null, "{", "}", 0, null, new Function1() { // from class: nv.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9048f.m36942f((C9048f) obj);
            }
        }, 25, null);
    }
}
