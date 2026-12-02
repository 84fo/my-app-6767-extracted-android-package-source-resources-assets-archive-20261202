package p121f4;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: renamed from: f4.q0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C4920q0 implements Parcelable {
    public static final Parcelable.Creator<C4920q0> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final String f19995a;

    /* JADX INFO: renamed from: b */
    public final String f19996b;

    /* JADX INFO: renamed from: c */
    public final boolean f19997c;

    /* JADX INFO: renamed from: d */
    public final boolean f19998d;

    /* JADX INFO: renamed from: e */
    public final int f19999e;

    /* JADX INFO: renamed from: f */
    public final int f20000f;

    /* JADX INFO: renamed from: g */
    public final String f20001g;

    /* JADX INFO: renamed from: h */
    public final boolean f20002h;

    /* JADX INFO: renamed from: i */
    public final boolean f20003i;

    /* JADX INFO: renamed from: j */
    public final boolean f20004j;

    /* JADX INFO: renamed from: k */
    public final boolean f20005k;

    /* JADX INFO: renamed from: l */
    public final int f20006l;

    /* JADX INFO: renamed from: m */
    public final String f20007m;

    /* JADX INFO: renamed from: n */
    public final int f20008n;

    /* JADX INFO: renamed from: o */
    public final boolean f20009o;

    /* JADX INFO: renamed from: f4.q0$a */
    public class a implements Parcelable.Creator<C4920q0> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4920q0 createFromParcel(Parcel parcel) {
            return new C4920q0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4920q0[] newArray(int i10) {
            return new C4920q0[i10];
        }
    }

    public C4920q0(ComponentCallbacksC4919q componentCallbacksC4919q) {
        this.f19995a = componentCallbacksC4919q.getClass().getName();
        this.f19996b = componentCallbacksC4919q.f19936f;
        this.f19997c = componentCallbacksC4919q.f19946p;
        this.f19998d = componentCallbacksC4919q.f19948r;
        this.f19999e = componentCallbacksC4919q.f19956z;
        this.f20000f = componentCallbacksC4919q.f19901A;
        this.f20001g = componentCallbacksC4919q.f19902B;
        this.f20002h = componentCallbacksC4919q.f19905E;
        this.f20003i = componentCallbacksC4919q.f19943m;
        this.f20004j = componentCallbacksC4919q.f19904D;
        this.f20005k = componentCallbacksC4919q.f19903C;
        this.f20006l = componentCallbacksC4919q.f19921U.ordinal();
        this.f20007m = componentCallbacksC4919q.f19939i;
        this.f20008n = componentCallbacksC4919q.f19940j;
        this.f20009o = componentCallbacksC4919q.f19913M;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public ComponentCallbacksC4919q m23547a(@NonNull C4937z c4937z, @NonNull ClassLoader classLoader) {
        ComponentCallbacksC4919q componentCallbacksC4919qMo23376a = c4937z.mo23376a(classLoader, this.f19995a);
        componentCallbacksC4919qMo23376a.f19936f = this.f19996b;
        componentCallbacksC4919qMo23376a.f19946p = this.f19997c;
        componentCallbacksC4919qMo23376a.f19948r = this.f19998d;
        componentCallbacksC4919qMo23376a.f19949s = true;
        componentCallbacksC4919qMo23376a.f19956z = this.f19999e;
        componentCallbacksC4919qMo23376a.f19901A = this.f20000f;
        componentCallbacksC4919qMo23376a.f19902B = this.f20001g;
        componentCallbacksC4919qMo23376a.f19905E = this.f20002h;
        componentCallbacksC4919qMo23376a.f19943m = this.f20003i;
        componentCallbacksC4919qMo23376a.f19904D = this.f20004j;
        componentCallbacksC4919qMo23376a.f19903C = this.f20005k;
        componentCallbacksC4919qMo23376a.f19921U = AbstractC0702l.b.values()[this.f20006l];
        componentCallbacksC4919qMo23376a.f19939i = this.f20007m;
        componentCallbacksC4919qMo23376a.f19940j = this.f20008n;
        componentCallbacksC4919qMo23376a.f19913M = this.f20009o;
        return componentCallbacksC4919qMo23376a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(Barcode.FORMAT_ITF);
        sb2.append("FragmentState{");
        sb2.append(this.f19995a);
        sb2.append(" (");
        sb2.append(this.f19996b);
        sb2.append(")}:");
        if (this.f19997c) {
            sb2.append(" fromLayout");
        }
        if (this.f19998d) {
            sb2.append(" dynamicContainer");
        }
        if (this.f20000f != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f20000f));
        }
        String str = this.f20001g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f20001g);
        }
        if (this.f20002h) {
            sb2.append(" retainInstance");
        }
        if (this.f20003i) {
            sb2.append(" removing");
        }
        if (this.f20004j) {
            sb2.append(" detached");
        }
        if (this.f20005k) {
            sb2.append(" hidden");
        }
        if (this.f20007m != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f20007m);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f20008n);
        }
        if (this.f20009o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19995a);
        parcel.writeString(this.f19996b);
        parcel.writeInt(this.f19997c ? 1 : 0);
        parcel.writeInt(this.f19998d ? 1 : 0);
        parcel.writeInt(this.f19999e);
        parcel.writeInt(this.f20000f);
        parcel.writeString(this.f20001g);
        parcel.writeInt(this.f20002h ? 1 : 0);
        parcel.writeInt(this.f20003i ? 1 : 0);
        parcel.writeInt(this.f20004j ? 1 : 0);
        parcel.writeInt(this.f20005k ? 1 : 0);
        parcel.writeInt(this.f20006l);
        parcel.writeString(this.f20007m);
        parcel.writeInt(this.f20008n);
        parcel.writeInt(this.f20009o ? 1 : 0);
    }

    public C4920q0(Parcel parcel) {
        this.f19995a = parcel.readString();
        this.f19996b = parcel.readString();
        this.f19997c = parcel.readInt() != 0;
        this.f19998d = parcel.readInt() != 0;
        this.f19999e = parcel.readInt();
        this.f20000f = parcel.readInt();
        this.f20001g = parcel.readString();
        this.f20002h = parcel.readInt() != 0;
        this.f20003i = parcel.readInt() != 0;
        this.f20004j = parcel.readInt() != 0;
        this.f20005k = parcel.readInt() != 0;
        this.f20006l = parcel.readInt();
        this.f20007m = parcel.readString();
        this.f20008n = parcel.readInt();
        this.f20009o = parcel.readInt() != 0;
    }
}
