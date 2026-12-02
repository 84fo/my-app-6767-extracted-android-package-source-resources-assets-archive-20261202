package hu;

import com.github.luben.zstd.BuildConfig;
import java.io.Serializable;
import java.lang.Enum;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.AbstractC7196d;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hu.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0003\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Lhu/c;", BuildConfig.FLAVOR, "T", "Lhu/a;", "Lkotlin/collections/d;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", BuildConfig.FLAVOR, "entries", "<init>", "([Ljava/lang/Enum;)V", BuildConfig.FLAVOR, "index", "e", "(I)Ljava/lang/Enum;", "element", BuildConfig.FLAVOR, "d", "(Ljava/lang/Enum;)Z", "f", "(Ljava/lang/Enum;)I", "g", "b", "[Ljava/lang/Enum;", "()I", "size", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6363c<T extends Enum<T>> extends AbstractC7196d<T> implements InterfaceC6361a<T>, Serializable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final T[] entries;

    public C6363c(@NotNull T[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.entries = entries;
    }

    @Override // p638kotlin.collections.AbstractC7192b
    /* JADX INFO: renamed from: b */
    public int get_size() {
        return this.entries.length;
    }

    @Override // p638kotlin.collections.AbstractC7192b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return m27376d((Enum) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m27376d(@NotNull T element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return ((Enum) C7214m.m30169O(this.entries, element.ordinal())) == element;
    }

    @Override // p638kotlin.collections.AbstractC7196d, java.util.List
    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public T get(int index) {
        AbstractC7196d.INSTANCE.m30076b(index, this.entries.length);
        return this.entries[index];
    }

    /* JADX INFO: renamed from: f */
    public int m27378f(@NotNull T element) {
        Intrinsics.checkNotNullParameter(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) C7214m.m30169O(this.entries, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public int m27379g(@NotNull T element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return m27378f(element);
    }

    @Override // p638kotlin.collections.AbstractC7196d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return m27378f((Enum) obj);
        }
        return -1;
    }

    @Override // p638kotlin.collections.AbstractC7196d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return m27379g((Enum) obj);
        }
        return -1;
    }
}
