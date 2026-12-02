package p242k9;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p329o9.AbstractBinderC9194x1;
import p329o9.C9177s;
import p329o9.InterfaceC9197y1;
import p617z9.BinderC13763b;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: k9.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC7077z extends AbstractBinderC9194x1 {

    /* JADX INFO: renamed from: a */
    public final int f27782a;

    public AbstractBinderC7077z(byte[] bArr) {
        C9177s.m37496a(bArr.length == 25);
        this.f27782a = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: u2 */
    public static byte[] m29601u2(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public final boolean equals(Object obj) {
        InterfaceC13762a interfaceC13762aZzd;
        if (!(obj instanceof InterfaceC9197y1)) {
            return false;
        }
        try {
            InterfaceC9197y1 interfaceC9197y1 = (InterfaceC9197y1) obj;
            if (interfaceC9197y1.zze() == this.f27782a && (interfaceC13762aZzd = interfaceC9197y1.zzd()) != null) {
                return Arrays.equals(mo29523t2(), (byte[]) BinderC13763b.m52295t2(interfaceC13762aZzd));
            }
            return false;
        } catch (RemoteException e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            return false;
        }
    }

    public final int hashCode() {
        return this.f27782a;
    }

    /* JADX INFO: renamed from: t2 */
    public abstract byte[] mo29523t2();

    @Override // p329o9.InterfaceC9197y1
    public final InterfaceC13762a zzd() {
        return BinderC13763b.m52296u2(mo29523t2());
    }

    @Override // p329o9.InterfaceC9197y1
    public final int zze() {
        return this.f27782a;
    }
}
