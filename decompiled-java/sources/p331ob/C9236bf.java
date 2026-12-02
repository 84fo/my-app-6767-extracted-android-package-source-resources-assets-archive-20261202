package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import p329o9.C9177s;
import p361p9.AbstractC9975a;

/* JADX INFO: renamed from: ob.bf */
/* JADX INFO: loaded from: classes.dex */
public final class C9236bf extends AbstractC9975a {
    public static final Parcelable.Creator<C9236bf> CREATOR = new C9253cf();

    /* JADX INFO: renamed from: f */
    public final int f35051f;

    /* JADX INFO: renamed from: g */
    public final String f35052g;

    /* JADX INFO: renamed from: h */
    public final long f35053h;

    /* JADX INFO: renamed from: i */
    public final Long f35054i;

    /* JADX INFO: renamed from: j */
    public final String f35055j;

    /* JADX INFO: renamed from: k */
    public final String f35056k;

    /* JADX INFO: renamed from: l */
    public final Double f35057l;

    public C9236bf(int i10, String str, long j10, Long l10, Float f10, String str2, String str3, Double d10) {
        this.f35051f = i10;
        this.f35052g = str;
        this.f35053h = j10;
        this.f35054i = l10;
        this.f35057l = i10 == 1 ? f10 != null ? Double.valueOf(f10.doubleValue()) : null : d10;
        this.f35055j = str2;
        this.f35056k = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C9253cf.m37686a(this, parcel, i10);
    }

    public final Object zza() {
        Long l10 = this.f35054i;
        if (l10 != null) {
            return l10;
        }
        Double d10 = this.f35057l;
        if (d10 != null) {
            return d10;
        }
        String str = this.f35055j;
        if (str != null) {
            return str;
        }
        return null;
    }

    public C9236bf(C9270df c9270df) {
        this(c9270df.f35142c, c9270df.f35143d, c9270df.f35144e, c9270df.f35141b);
    }

    public C9236bf(String str, long j10, Object obj, String str2) {
        C9177s.m37501f(str);
        this.f35051f = 2;
        this.f35052g = str;
        this.f35053h = j10;
        this.f35056k = str2;
        if (obj == null) {
            this.f35054i = null;
            this.f35057l = null;
            this.f35055j = null;
            return;
        }
        if (obj instanceof Long) {
            this.f35054i = (Long) obj;
            this.f35057l = null;
            this.f35055j = null;
        } else if (obj instanceof String) {
            this.f35054i = null;
            this.f35057l = null;
            this.f35055j = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f35054i = null;
                this.f35057l = (Double) obj;
                this.f35055j = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
