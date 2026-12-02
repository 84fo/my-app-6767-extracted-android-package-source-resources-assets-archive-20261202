package p638kotlin.text;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import hu.C6362b;
import hu.InterfaceC6361a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: kotlin.text.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m29992d2 = {"Lkotlin/text/m;", "Lkotlin/text/d;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", "mask", "<init>", "(Ljava/lang/String;III)V", "a", "I", "getValue", "()I", "b", "getMask", "c", "d", "e", "f", "g", "h", "i", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public enum EnumC7307m implements InterfaceC7298d {
    IGNORE_CASE(2, 0, 2, null),
    MULTILINE(8, 0, 2, null),
    LITERAL(16, 0, 2, null),
    UNIX_LINES(1, 0, 2, null),
    COMMENTS(4, 0, 2, null),
    DOT_MATCHES_ALL(32, 0, 2, null),
    CANON_EQ(Barcode.FORMAT_ITF, 0, 2, null);


    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ InterfaceC6361a f28306k = C6362b.m27375a(m30599a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int mask;

    EnumC7307m(int i10, int i11) {
        this.value = i10;
        this.mask = i11;
    }

    @Override // p638kotlin.text.InterfaceC7298d
    public int getValue() {
        return this.value;
    }

    /* synthetic */ EnumC7307m(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i12 & 2) != 0 ? i10 : i11);
    }
}
