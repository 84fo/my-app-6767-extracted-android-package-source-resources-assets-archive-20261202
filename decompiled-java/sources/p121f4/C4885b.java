package p121f4;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import java.util.ArrayList;

/* JADX INFO: renamed from: f4.b */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C4885b implements Parcelable {
    public static final Parcelable.Creator<C4885b> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int[] f19656a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<String> f19657b;

    /* JADX INFO: renamed from: c */
    public final int[] f19658c;

    /* JADX INFO: renamed from: d */
    public final int[] f19659d;

    /* JADX INFO: renamed from: e */
    public final int f19660e;

    /* JADX INFO: renamed from: f */
    public final String f19661f;

    /* JADX INFO: renamed from: g */
    public final int f19662g;

    /* JADX INFO: renamed from: h */
    public final int f19663h;

    /* JADX INFO: renamed from: i */
    public final CharSequence f19664i;

    /* JADX INFO: renamed from: j */
    public final int f19665j;

    /* JADX INFO: renamed from: k */
    public final CharSequence f19666k;

    /* JADX INFO: renamed from: l */
    public final ArrayList<String> f19667l;

    /* JADX INFO: renamed from: m */
    public final ArrayList<String> f19668m;

    /* JADX INFO: renamed from: n */
    public final boolean f19669n;

    /* JADX INFO: renamed from: f4.b$a */
    public class a implements Parcelable.Creator<C4885b> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4885b createFromParcel(Parcel parcel) {
            return new C4885b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4885b[] newArray(int i10) {
            return new C4885b[i10];
        }
    }

    public C4885b(C4882a c4882a) {
        int size = c4882a.f20027c.size();
        this.f19656a = new int[size * 6];
        if (!c4882a.f20033i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f19657b = new ArrayList<>(size);
        this.f19658c = new int[size];
        this.f19659d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC4926t0.a aVar = c4882a.f20027c.get(i11);
            int i12 = i10 + 1;
            this.f19656a[i10] = aVar.f20044a;
            ArrayList<String> arrayList = this.f19657b;
            ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
            arrayList.add(componentCallbacksC4919q != null ? componentCallbacksC4919q.f19936f : null);
            int[] iArr = this.f19656a;
            iArr[i12] = aVar.f20046c ? 1 : 0;
            iArr[i10 + 2] = aVar.f20047d;
            iArr[i10 + 3] = aVar.f20048e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f20049f;
            i10 += 6;
            iArr[i13] = aVar.f20050g;
            this.f19658c[i11] = aVar.f20051h.ordinal();
            this.f19659d[i11] = aVar.f20052i.ordinal();
        }
        this.f19660e = c4882a.f20032h;
        this.f19661f = c4882a.f20035k;
        this.f19662g = c4882a.f19647v;
        this.f19663h = c4882a.f20036l;
        this.f19664i = c4882a.f20037m;
        this.f19665j = c4882a.f20038n;
        this.f19666k = c4882a.f20039o;
        this.f19667l = c4882a.f20040p;
        this.f19668m = c4882a.f20041q;
        this.f19669n = c4882a.f20042r;
    }

    /* JADX INFO: renamed from: a */
    public final void m23103a(@NonNull C4882a c4882a) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f19656a.length) {
                c4882a.f20032h = this.f19660e;
                c4882a.f20035k = this.f19661f;
                c4882a.f20033i = true;
                c4882a.f20036l = this.f19663h;
                c4882a.f20037m = this.f19664i;
                c4882a.f20038n = this.f19665j;
                c4882a.f20039o = this.f19666k;
                c4882a.f20040p = this.f19667l;
                c4882a.f20041q = this.f19668m;
                c4882a.f20042r = this.f19669n;
                return;
            }
            AbstractC4926t0.a aVar = new AbstractC4926t0.a();
            int i12 = i10 + 1;
            aVar.f20044a = this.f19656a[i10];
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Instantiate " + c4882a + " op #" + i11 + " base fragment #" + this.f19656a[i12]);
            }
            aVar.f20051h = AbstractC0702l.b.values()[this.f19658c[i11]];
            aVar.f20052i = AbstractC0702l.b.values()[this.f19659d[i11]];
            int[] iArr = this.f19656a;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f20046c = z10;
            int i14 = iArr[i13];
            aVar.f20047d = i14;
            int i15 = iArr[i10 + 3];
            aVar.f20048e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar.f20049f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar.f20050g = i18;
            c4882a.f20028d = i14;
            c4882a.f20029e = i15;
            c4882a.f20030f = i17;
            c4882a.f20031g = i18;
            c4882a.m23602e(aVar);
            i11++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C4882a m23104f(@NonNull AbstractC4908k0 abstractC4908k0) {
        C4882a c4882a = new C4882a(abstractC4908k0);
        m23103a(c4882a);
        c4882a.f19647v = this.f19662g;
        for (int i10 = 0; i10 < this.f19657b.size(); i10++) {
            String str = this.f19657b.get(i10);
            if (str != null) {
                c4882a.f20027c.get(i10).f20045b = abstractC4908k0.m23331k0(str);
            }
        }
        c4882a.m23086u(1);
        return c4882a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f19656a);
        parcel.writeStringList(this.f19657b);
        parcel.writeIntArray(this.f19658c);
        parcel.writeIntArray(this.f19659d);
        parcel.writeInt(this.f19660e);
        parcel.writeString(this.f19661f);
        parcel.writeInt(this.f19662g);
        parcel.writeInt(this.f19663h);
        TextUtils.writeToParcel(this.f19664i, parcel, 0);
        parcel.writeInt(this.f19665j);
        TextUtils.writeToParcel(this.f19666k, parcel, 0);
        parcel.writeStringList(this.f19667l);
        parcel.writeStringList(this.f19668m);
        parcel.writeInt(this.f19669n ? 1 : 0);
    }

    public C4885b(Parcel parcel) {
        this.f19656a = parcel.createIntArray();
        this.f19657b = parcel.createStringArrayList();
        this.f19658c = parcel.createIntArray();
        this.f19659d = parcel.createIntArray();
        this.f19660e = parcel.readInt();
        this.f19661f = parcel.readString();
        this.f19662g = parcel.readInt();
        this.f19663h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f19664i = (CharSequence) creator.createFromParcel(parcel);
        this.f19665j = parcel.readInt();
        this.f19666k = (CharSequence) creator.createFromParcel(parcel);
        this.f19667l = parcel.createStringArrayList();
        this.f19668m = parcel.createStringArrayList();
        this.f19669n = parcel.readInt() != 0;
    }
}
