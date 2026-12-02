package p361p9;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: renamed from: p9.b */
/* JADX INFO: loaded from: classes.dex */
public class C9976b {

    /* JADX INFO: renamed from: p9.b$a */
    public static class a extends RuntimeException {
        public a(@NonNull String str, @NonNull Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb2.append(str);
            sb2.append(" Parcel: pos=");
            sb2.append(iDataPosition);
            sb2.append(" size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: A */
    public static short m39876A(@NonNull Parcel parcel, int i10) {
        m39880E(parcel, i10, 4);
        return (short) parcel.readInt();
    }

    /* JADX INFO: renamed from: B */
    public static int m39877B(@NonNull Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: C */
    public static void m39878C(@NonNull Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + m39877B(parcel, i10));
    }

    /* JADX INFO: renamed from: D */
    public static int m39879D(@NonNull Parcel parcel) {
        int iM39902u = m39902u(parcel);
        int iM39877B = m39877B(parcel, iM39902u);
        int iM39895n = m39895n(iM39902u);
        int iDataPosition = parcel.dataPosition();
        if (iM39895n != 20293) {
            throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iM39902u))), parcel);
        }
        int i10 = iM39877B + iDataPosition;
        if (i10 >= iDataPosition && i10 <= parcel.dataSize()) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i10).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i10);
        throw new a(sb2.toString(), parcel);
    }

    /* JADX INFO: renamed from: E */
    public static void m39880E(Parcel parcel, int i10, int i11) {
        int iM39877B = m39877B(parcel, i10);
        if (iM39877B == i11) {
            return;
        }
        String hexString = Integer.toHexString(iM39877B);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(iM39877B).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(iM39877B);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new a(sb2.toString(), parcel);
    }

    /* JADX INFO: renamed from: F */
    public static void m39881F(Parcel parcel, int i10, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        String hexString = Integer.toHexString(i11);
        int length = String.valueOf(i12).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(i11).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i12);
        sb2.append(" got ");
        sb2.append(i11);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new a(sb2.toString(), parcel);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static boolean[] m39882a(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iM39877B);
        return zArrCreateBooleanArray;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static Bundle m39883b(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM39877B);
        return bundle;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static byte[] m39884c(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM39877B);
        return bArrCreateByteArray;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static byte[][] m39885d(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        byte[][] bArr = new byte[i11][];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iM39877B);
        return bArr;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static int[] m39886e(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iM39877B);
        return iArrCreateIntArray;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public static ArrayList<Integer> m39887f(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i11 = parcel.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iM39877B);
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static <T extends Parcelable> T m39888g(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM39877B);
        return tCreateFromParcel;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public static String m39889h(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM39877B);
        return string;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public static String[] m39890i(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iM39877B);
        return strArrCreateStringArray;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public static ArrayList<String> m39891j(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM39877B);
        return arrayListCreateStringArrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public static <T> T[] m39892k(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM39877B);
        return tArr;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public static <T> ArrayList<T> m39893l(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM39877B);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: m */
    public static void m39894m(@NonNull Parcel parcel, int i10) {
        if (parcel.dataPosition() == i10) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 26);
        sb2.append("Overread allowed size end=");
        sb2.append(i10);
        throw new a(sb2.toString(), parcel);
    }

    /* JADX INFO: renamed from: n */
    public static int m39895n(int i10) {
        return (char) i10;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m39896o(@NonNull Parcel parcel, int i10) {
        m39880E(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public static Boolean m39897p(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        if (iM39877B == 0) {
            return null;
        }
        m39881F(parcel, i10, iM39877B, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    /* JADX INFO: renamed from: q */
    public static double m39898q(@NonNull Parcel parcel, int i10) {
        m39880E(parcel, i10, 8);
        return parcel.readDouble();
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public static Double m39899r(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        if (iM39877B == 0) {
            return null;
        }
        m39881F(parcel, i10, iM39877B, 8);
        return Double.valueOf(parcel.readDouble());
    }

    /* JADX INFO: renamed from: s */
    public static float m39900s(@NonNull Parcel parcel, int i10) {
        m39880E(parcel, i10, 4);
        return parcel.readFloat();
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public static Float m39901t(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        if (iM39877B == 0) {
            return null;
        }
        m39881F(parcel, i10, iM39877B, 4);
        return Float.valueOf(parcel.readFloat());
    }

    /* JADX INFO: renamed from: u */
    public static int m39902u(@NonNull Parcel parcel) {
        return parcel.readInt();
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public static IBinder m39903v(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM39877B == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM39877B);
        return strongBinder;
    }

    /* JADX INFO: renamed from: w */
    public static int m39904w(@NonNull Parcel parcel, int i10) {
        m39880E(parcel, i10, 4);
        return parcel.readInt();
    }

    @NonNull
    /* JADX INFO: renamed from: x */
    public static Integer m39905x(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        if (iM39877B == 0) {
            return null;
        }
        m39881F(parcel, i10, iM39877B, 4);
        return Integer.valueOf(parcel.readInt());
    }

    /* JADX INFO: renamed from: y */
    public static long m39906y(@NonNull Parcel parcel, int i10) {
        m39880E(parcel, i10, 8);
        return parcel.readLong();
    }

    @NonNull
    /* JADX INFO: renamed from: z */
    public static Long m39907z(@NonNull Parcel parcel, int i10) {
        int iM39877B = m39877B(parcel, i10);
        if (iM39877B == 0) {
            return null;
        }
        m39881F(parcel, i10, iM39877B, 8);
        return Long.valueOf(parcel.readLong());
    }
}
