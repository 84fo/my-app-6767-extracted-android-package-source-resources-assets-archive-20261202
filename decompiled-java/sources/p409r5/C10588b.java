package p409r5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Method;
import p519w1.C12396a;

/* JADX INFO: renamed from: r5.b */
/* JADX INFO: loaded from: classes.dex */
public class C10588b extends AbstractC10587a {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f39548d;

    /* JADX INFO: renamed from: e */
    public final Parcel f39549e;

    /* JADX INFO: renamed from: f */
    public final int f39550f;

    /* JADX INFO: renamed from: g */
    public final int f39551g;

    /* JADX INFO: renamed from: h */
    public final String f39552h;

    /* JADX INFO: renamed from: i */
    public int f39553i;

    /* JADX INFO: renamed from: j */
    public int f39554j;

    /* JADX INFO: renamed from: k */
    public int f39555k;

    public C10588b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), BuildConfig.FLAVOR, new C12396a(), new C12396a(), new C12396a());
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: A */
    public void mo41875A(byte[] bArr) {
        if (bArr == null) {
            this.f39549e.writeInt(-1);
        } else {
            this.f39549e.writeInt(bArr.length);
            this.f39549e.writeByteArray(bArr);
        }
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: C */
    public void mo41877C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f39549e, 0);
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: E */
    public void mo41879E(int i10) {
        this.f39549e.writeInt(i10);
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: G */
    public void mo41881G(Parcelable parcelable) {
        this.f39549e.writeParcelable(parcelable, 0);
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: I */
    public void mo41883I(String str) {
        this.f39549e.writeString(str);
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: a */
    public void mo41889a() {
        int i10 = this.f39553i;
        if (i10 >= 0) {
            int i11 = this.f39548d.get(i10);
            int iDataPosition = this.f39549e.dataPosition();
            this.f39549e.setDataPosition(i11);
            this.f39549e.writeInt(iDataPosition - i11);
            this.f39549e.setDataPosition(iDataPosition);
        }
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: b */
    public AbstractC10587a mo41890b() {
        Parcel parcel = this.f39549e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f39554j;
        if (i10 == this.f39550f) {
            i10 = this.f39551g;
        }
        return new C10588b(parcel, iDataPosition, i10, this.f39552h + "  ", this.f39545a, this.f39546b, this.f39547c);
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: g */
    public boolean mo41895g() {
        return this.f39549e.readInt() != 0;
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: i */
    public byte[] mo41897i() {
        int i10 = this.f39549e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f39549e.readByteArray(bArr);
        return bArr;
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: k */
    public CharSequence mo41899k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f39549e);
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: m */
    public boolean mo41901m(int i10) {
        while (this.f39554j < this.f39551g) {
            int i11 = this.f39555k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f39549e.setDataPosition(this.f39554j);
            int i12 = this.f39549e.readInt();
            this.f39555k = this.f39549e.readInt();
            this.f39554j += i12;
        }
        return this.f39555k == i10;
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: o */
    public int mo41903o() {
        return this.f39549e.readInt();
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: q */
    public <T extends Parcelable> T mo41905q() {
        return (T) this.f39549e.readParcelable(getClass().getClassLoader());
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: s */
    public String mo41907s() {
        return this.f39549e.readString();
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: w */
    public void mo41911w(int i10) {
        mo41889a();
        this.f39553i = i10;
        this.f39548d.put(i10, this.f39549e.dataPosition());
        mo41879E(0);
        mo41879E(i10);
    }

    @Override // p409r5.AbstractC10587a
    /* JADX INFO: renamed from: y */
    public void mo41913y(boolean z10) {
        this.f39549e.writeInt(z10 ? 1 : 0);
    }

    public C10588b(Parcel parcel, int i10, int i11, String str, C12396a<String, Method> c12396a, C12396a<String, Method> c12396a2, C12396a<String, Class> c12396a3) {
        super(c12396a, c12396a2, c12396a3);
        this.f39548d = new SparseIntArray();
        this.f39553i = -1;
        this.f39555k = -1;
        this.f39549e = parcel;
        this.f39550f = i10;
        this.f39551g = i11;
        this.f39554j = i10;
        this.f39552h = str;
    }
}
