package com.google.android.gms.fido.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import p128fb.C5058j4;
import p128fb.C5076m4;

/* JADX INFO: loaded from: classes.dex */
public enum Transport implements ReflectedParcelable {
    BLUETOOTH_CLASSIC("bt"),
    BLUETOOTH_LOW_ENERGY("ble"),
    NFC("nfc"),
    USB("usb"),
    INTERNAL("internal"),
    HYBRID("cable"),
    HYBRID_V2("hybrid");


    @NonNull
    public static final Parcelable.Creator<Transport> CREATOR = new Parcelable.Creator() { // from class: com.google.android.gms.fido.common.a
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return Transport.m9800a(parcel.readString());
            } catch (Transport.C1821a e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i10) {
            return new Transport[i10];
        }
    };

    /* JADX INFO: renamed from: a */
    public final String f8061a;

    /* JADX INFO: renamed from: com.google.android.gms.fido.common.Transport$a */
    public static class C1821a extends Exception {
        public C1821a(@NonNull String str) {
            super(str);
        }
    }

    Transport(String str) {
        this.f8061a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Transport m9800a(@NonNull String str) throws C1821a {
        if (str.equals("hybrid") && (!C5058j4.m23968a() || !C5076m4.m23995a())) {
            return HYBRID;
        }
        for (Transport transport : values()) {
            if (str.equals(transport.f8061a)) {
                return transport;
            }
        }
        throw new C1821a(String.format("Transport %s not supported", str));
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public static List<Transport> m9801k(@NonNull JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        HashSet hashSet = new HashSet(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String string = jSONArray.getString(i10);
            if (string != null && !string.isEmpty()) {
                try {
                    hashSet.add(m9800a(string));
                } catch (C1821a unused) {
                    Log.w("Transport", "Ignoring unrecognized transport ".concat(string));
                }
            }
        }
        return new ArrayList(hashSet);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.f8061a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f8061a);
    }
}
