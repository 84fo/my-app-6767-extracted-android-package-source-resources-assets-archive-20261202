package com.google.android.gms.common.data;

import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import p306n9.C8658h;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public final class DataHolder extends AbstractC9975a implements Closeable {

    @NonNull
    public static final Parcelable.Creator<DataHolder> CREATOR = new C8658h();

    /* JADX INFO: renamed from: p */
    public static final C1807a f8008p = new C1808a(new String[0], null);

    /* JADX INFO: renamed from: f */
    public final int f8009f;

    /* JADX INFO: renamed from: g */
    public final String[] f8010g;

    /* JADX INFO: renamed from: h */
    public Bundle f8011h;

    /* JADX INFO: renamed from: i */
    public final CursorWindow[] f8012i;

    /* JADX INFO: renamed from: j */
    public final int f8013j;

    /* JADX INFO: renamed from: k */
    public final Bundle f8014k;

    /* JADX INFO: renamed from: l */
    public int[] f8015l;

    /* JADX INFO: renamed from: m */
    public int f8016m;

    /* JADX INFO: renamed from: n */
    public boolean f8017n = false;

    /* JADX INFO: renamed from: o */
    public boolean f8018o = true;

    /* JADX INFO: renamed from: com.google.android.gms.common.data.DataHolder$a */
    public static class C1807a {

        /* JADX INFO: renamed from: a */
        public final String[] f8019a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f8020b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final HashMap f8021c = new HashMap();
    }

    public DataHolder(int i10, String[] strArr, CursorWindow[] cursorWindowArr, int i11, Bundle bundle) {
        this.f8009f = i10;
        this.f8010g = strArr;
        this.f8012i = cursorWindowArr;
        this.f8013j = i11;
        this.f8014k = bundle;
    }

    /* JADX INFO: renamed from: A3 */
    public int m9770A3(@NonNull String str, int i10, int i11) {
        m9780K3(str, i10);
        return this.f8012i[i11].getInt(i10, this.f8011h.getInt(str));
    }

    /* JADX INFO: renamed from: B3 */
    public long m9771B3(@NonNull String str, int i10, int i11) {
        m9780K3(str, i10);
        return this.f8012i[i11].getLong(i10, this.f8011h.getInt(str));
    }

    /* JADX INFO: renamed from: C3 */
    public Bundle m9772C3() {
        return this.f8014k;
    }

    /* JADX INFO: renamed from: D3 */
    public int m9773D3() {
        return this.f8013j;
    }

    @NonNull
    /* JADX INFO: renamed from: E3 */
    public String m9774E3(@NonNull String str, int i10, int i11) {
        m9780K3(str, i10);
        return this.f8012i[i11].getString(i10, this.f8011h.getInt(str));
    }

    /* JADX INFO: renamed from: F3 */
    public int m9775F3(int i10) {
        int length;
        int i11 = 0;
        C9177s.m37511p(i10 >= 0 && i10 < this.f8016m);
        while (true) {
            int[] iArr = this.f8015l;
            length = iArr.length;
            if (i11 >= length) {
                break;
            }
            if (i10 < iArr[i11]) {
                i11--;
                break;
            }
            i11++;
        }
        return i11 == length ? i11 - 1 : i11;
    }

    /* JADX INFO: renamed from: G3 */
    public boolean m9776G3(@NonNull String str) {
        return this.f8011h.containsKey(str);
    }

    /* JADX INFO: renamed from: H3 */
    public boolean m9777H3(@NonNull String str, int i10, int i11) {
        m9780K3(str, i10);
        return this.f8012i[i11].isNull(i10, this.f8011h.getInt(str));
    }

    /* JADX INFO: renamed from: I3 */
    public final float m9778I3(@NonNull String str, int i10, int i11) {
        m9780K3(str, i10);
        return this.f8012i[i11].getFloat(i10, this.f8011h.getInt(str));
    }

    /* JADX INFO: renamed from: J3 */
    public final void m9779J3() {
        this.f8011h = new Bundle();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            String[] strArr = this.f8010g;
            if (i11 >= strArr.length) {
                break;
            }
            this.f8011h.putInt(strArr[i11], i11);
            i11++;
        }
        this.f8015l = new int[this.f8012i.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.f8012i;
            if (i10 >= cursorWindowArr.length) {
                this.f8016m = numRows;
                return;
            }
            this.f8015l[i10] = numRows;
            numRows += this.f8012i[i10].getNumRows() - (numRows - cursorWindowArr[i10].getStartPosition());
            i10++;
        }
    }

    /* JADX INFO: renamed from: K3 */
    public final void m9780K3(String str, int i10) {
        Bundle bundle = this.f8011h;
        if (bundle == null || !bundle.containsKey(str)) {
            throw new IllegalArgumentException("No such column: ".concat(String.valueOf(str)));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i10 < 0 || i10 >= this.f8016m) {
            throw new CursorIndexOutOfBoundsException(i10, this.f8016m);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m9781a(@NonNull String str, int i10, int i11) {
        m9780K3(str, i10);
        return this.f8012i[i11].getLong(i10, this.f8011h.getInt(str)) == 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.f8017n) {
                    this.f8017n = true;
                    int i10 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.f8012i;
                        if (i10 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i10].close();
                        i10++;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f8018o && this.f8012i.length > 0 && !isClosed()) {
                close();
                Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.f8016m;
    }

    public boolean isClosed() {
        boolean z10;
        synchronized (this) {
            z10 = this.f8017n;
        }
        return z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String[] strArr = this.f8010g;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39934w(parcel, 1, strArr, false);
        C9977c.m39936y(parcel, 2, this.f8012i, i10, false);
        C9977c.m39925n(parcel, 3, m9773D3());
        C9977c.m39917f(parcel, 4, m9772C3(), false);
        C9977c.m39925n(parcel, 1000, this.f8009f);
        C9977c.m39913b(parcel, iM39912a);
        if ((i10 & 1) != 0) {
            close();
        }
    }
}
