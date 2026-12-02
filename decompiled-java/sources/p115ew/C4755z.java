package p115ew;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.AbstractC7196d;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7228t;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.z */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u001aB!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0017¨\u0006\u001b"}, m29992d2 = {"Lew/z;", "Lkotlin/collections/d;", "Lew/h;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", BuildConfig.FLAVOR, "byteStrings", BuildConfig.FLAVOR, "trie", "<init>", "([Lew/h;[I)V", BuildConfig.FLAVOR, "index", "e", "(I)Lew/h;", "b", "[Lew/h;", "f", "()[Lew/h;", "c", "[I", "g", "()[I", "()I", "size", "d", "a", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4755z extends AbstractC7196d<C4728h> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4728h[] byteStrings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final int[] trie;

    /* JADX INFO: renamed from: ew.z$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ[\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\n*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Lew/z$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lew/h;", "byteStrings", "Lew/z;", "d", "([Lew/h;)Lew/z;", BuildConfig.FLAVOR, "nodeOffset", "Lew/e;", "node", BuildConfig.FLAVOR, "byteStringOffset", BuildConfig.FLAVOR, "fromIndex", "toIndex", "indexes", BuildConfig.FLAVOR, "a", "(JLew/e;ILjava/util/List;IILjava/util/List;)V", "c", "(Lew/e;)J", "intCount", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m22582b(Companion companion, long j10, C4722e c4722e, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            companion.m22583a(j10, c4722e, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        /* JADX INFO: renamed from: a */
        public final void m22583a(long nodeOffset, C4722e node, int byteStringOffset, List<? extends C4728h> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) {
            int i10;
            int i11;
            int i12;
            long j10;
            int i13 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i14 = fromIndex; i14 < toIndex; i14++) {
                if (byteStrings.get(i14).m22450I() < i13) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C4728h c4728h = byteStrings.get(fromIndex);
            C4728h c4728h2 = byteStrings.get(toIndex - 1);
            if (i13 == c4728h.m22450I()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i15 = fromIndex + 1;
                C4728h c4728h3 = byteStrings.get(i15);
                i10 = i15;
                i11 = iIntValue;
                c4728h = c4728h3;
            } else {
                i10 = fromIndex;
                i11 = -1;
            }
            if (c4728h.m22462k(i13) == c4728h2.m22462k(i13)) {
                int iMin = Math.min(c4728h.m22450I(), c4728h2.m22450I());
                int i16 = 0;
                for (int i17 = i13; i17 < iMin && c4728h.m22462k(i17) == c4728h2.m22462k(i17); i17++) {
                    i16++;
                }
                long jM22584c = nodeOffset + m22584c(node) + ((long) 2) + ((long) i16) + 1;
                node.writeInt(-i16);
                node.writeInt(i11);
                int i18 = i13 + i16;
                while (i13 < i18) {
                    node.writeInt(c4728h.m22462k(i13) & 255);
                    i13++;
                }
                if (i10 + 1 == toIndex) {
                    if (i18 != byteStrings.get(i10).m22450I()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    node.writeInt(indexes.get(i10).intValue());
                    return;
                } else {
                    C4722e c4722e = new C4722e();
                    node.writeInt(((int) (m22584c(c4722e) + jM22584c)) * (-1));
                    m22583a(jM22584c, c4722e, i18, byteStrings, i10, toIndex, indexes);
                    node.mo22398h3(c4722e);
                    return;
                }
            }
            int i19 = 1;
            for (int i20 = i10 + 1; i20 < toIndex; i20++) {
                if (byteStrings.get(i20 - 1).m22462k(i13) != byteStrings.get(i20).m22462k(i13)) {
                    i19++;
                }
            }
            long jM22584c2 = nodeOffset + m22584c(node) + ((long) 2) + ((long) (i19 * 2));
            node.writeInt(i19);
            node.writeInt(i11);
            for (int i21 = i10; i21 < toIndex; i21++) {
                byte bM22462k = byteStrings.get(i21).m22462k(i13);
                if (i21 == i10 || bM22462k != byteStrings.get(i21 - 1).m22462k(i13)) {
                    node.writeInt(bM22462k & 255);
                }
            }
            C4722e c4722e2 = new C4722e();
            while (i10 < toIndex) {
                byte bM22462k2 = byteStrings.get(i10).m22462k(i13);
                int i22 = i10 + 1;
                int i23 = i22;
                while (true) {
                    if (i23 >= toIndex) {
                        i12 = toIndex;
                        break;
                    } else {
                        if (bM22462k2 != byteStrings.get(i23).m22462k(i13)) {
                            i12 = i23;
                            break;
                        }
                        i23++;
                    }
                }
                if (i22 == i12 && i13 + 1 == byteStrings.get(i10).m22450I()) {
                    node.writeInt(indexes.get(i10).intValue());
                    j10 = jM22584c2;
                } else {
                    node.writeInt(((int) (m22584c(c4722e2) + jM22584c2)) * (-1));
                    j10 = jM22584c2;
                    m22583a(j10, c4722e2, i13 + 1, byteStrings, i10, i12, indexes);
                }
                jM22584c2 = j10;
                i10 = i12;
            }
            node.mo22398h3(c4722e2);
        }

        /* JADX INFO: renamed from: c */
        public final long m22584c(C4722e c4722e) {
            return c4722e.getSize() / ((long) 4);
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C4755z m22585d(@NotNull C4728h... byteStrings) {
            Intrinsics.checkNotNullParameter(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (byteStrings.length == 0) {
                return new C4755z(new C4728h[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listM30192l0 = C7214m.m30192l0(byteStrings);
            C7228t.m30241x(listM30192l0);
            int size = listM30192l0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(-1);
            }
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                arrayList.set(C7220p.m30214j(listM30192l0, byteStrings[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((C4728h) listM30192l0.get(0)).m22450I() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < listM30192l0.size()) {
                C4728h c4728h = (C4728h) listM30192l0.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listM30192l0.size()) {
                    C4728h c4728h2 = (C4728h) listM30192l0.get(i15);
                    if (!c4728h2.m22451J(c4728h)) {
                        break;
                    }
                    if (c4728h2.m22450I() == c4728h.m22450I()) {
                        throw new IllegalArgumentException(("duplicate option: " + c4728h2).toString());
                    }
                    if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                        listM30192l0.remove(i15);
                        ((Number) arrayList.remove(i15)).intValue();
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            C4722e c4722e = new C4722e();
            m22582b(this, 0L, c4722e, 0, listM30192l0, 0, 0, arrayList, 53, null);
            int iM22584c = (int) m22584c(c4722e);
            int[] iArr = new int[iM22584c];
            for (int i16 = 0; i16 < iM22584c; i16++) {
                iArr[i16] = c4722e.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            return new C4755z((C4728h[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C4755z(C4728h[] c4728hArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4728hArr, iArr);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final C4755z m22574j(@NotNull C4728h... c4728hArr) {
        return INSTANCE.m22585d(c4728hArr);
    }

    @Override // p638kotlin.collections.AbstractC7192b
    /* JADX INFO: renamed from: b */
    public int getSize() {
        return this.byteStrings.length;
    }

    @Override // p638kotlin.collections.AbstractC7192b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C4728h) {
            return m22576d((C4728h) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ boolean m22576d(C4728h c4728h) {
        return super.contains(c4728h);
    }

    @Override // p638kotlin.collections.AbstractC7196d, java.util.List
    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C4728h get(int index) {
        return this.byteStrings[index];
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final C4728h[] getByteStrings() {
        return this.byteStrings;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    /* JADX INFO: renamed from: h */
    public /* bridge */ int m22580h(C4728h c4728h) {
        return super.indexOf(c4728h);
    }

    /* JADX INFO: renamed from: i */
    public /* bridge */ int m22581i(C4728h c4728h) {
        return super.lastIndexOf(c4728h);
    }

    @Override // p638kotlin.collections.AbstractC7196d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C4728h) {
            return m22580h((C4728h) obj);
        }
        return -1;
    }

    @Override // p638kotlin.collections.AbstractC7196d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C4728h) {
            return m22581i((C4728h) obj);
        }
        return -1;
    }

    public C4755z(C4728h[] c4728hArr, int[] iArr) {
        this.byteStrings = c4728hArr;
        this.trie = iArr;
    }
}
