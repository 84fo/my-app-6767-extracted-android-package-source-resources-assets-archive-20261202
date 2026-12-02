package p331ob;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C2148r6;
import com.google.android.gms.internal.measurement.C2166s6;
import com.google.android.gms.internal.measurement.C2238w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.qf */
/* JADX INFO: loaded from: classes.dex */
public final class C9490qf {

    /* JADX INFO: renamed from: a */
    public C2166s6 f35866a;

    /* JADX INFO: renamed from: b */
    public Long f35867b;

    /* JADX INFO: renamed from: c */
    public long f35868c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9271e f35869d;

    public /* synthetic */ C9490qf(C9271e c9271e, byte[] bArr) {
        Objects.requireNonNull(c9271e);
        this.f35869d = c9271e;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX INFO: renamed from: a */
    public final C2166s6 m38159a(String str, C2166s6 c2166s6) {
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj;
        String strM11171I = c2166s6.m11171I();
        List listM11168F = c2166s6.m11168F();
        C9271e c9271e = this.f35869d;
        C9570ve c9570ve = c9271e.f36236b;
        c9570ve.m38327K0();
        Long l10 = (Long) C9219af.m37587u(c2166s6, "_eid");
        if (l10 != null) {
            if (strM11171I.equals("_ep")) {
                C9177s.m37507l(l10);
                c9570ve.m38327K0();
                String str2 = (String) C9219af.m37587u(c2166s6, "_en");
                ?? r10 = 0;
                if (TextUtils.isEmpty(str2)) {
                    c9271e.f35744a.mo38001a().m37622p().m38562b("Extra parameter without an event name. eventId", l10);
                    return null;
                }
                if (this.f35866a == null || this.f35867b == null || l10.longValue() != this.f35867b.longValue()) {
                    C9571w c9571wM38319F0 = c9570ve.m38319F0();
                    c9571wM38319F0.mo37719h();
                    c9571wM38319F0.m37847j();
                    try {
                        try {
                            cursorRawQuery = c9571wM38319F0.m38463u0().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l10.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        pairCreate = Pair.create((C2166s6) ((C2148r6) C9219af.m37578W(C2166s6.m11165P(), cursorRawQuery.getBlob(0))).m10620v(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                    } catch (IOException e10) {
                                        c9571wM38319F0.f35744a.mo38001a().m37621o().m38564d("Failed to merge main event. appId, eventId", C9227b6.m37616x(str), l10, e10);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                    if (pairCreate != null || (obj = pairCreate.first) == null) {
                                        this.f35869d.f35744a.mo38001a().m37622p().m38563c("Extra parameter without existing main event. eventName, eventId", str2, l10);
                                        return null;
                                    }
                                    this.f35866a = (C2166s6) obj;
                                    this.f35868c = ((Long) pairCreate.second).longValue();
                                    this.f35869d.f36236b.m38327K0();
                                    this.f35867b = (Long) C9219af.m37587u(this.f35866a, "_eid");
                                } else {
                                    c9571wM38319F0.f35744a.mo38001a().m37629w().m38561a("Main event not found");
                                }
                            } catch (SQLiteException e11) {
                                e = e11;
                                c9571wM38319F0.f35744a.mo38001a().m37621o().m38562b("Error selecting main event", e);
                                if (cursorRawQuery != null) {
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                this.f35869d.f35744a.mo38001a().m37622p().m38563c("Extra parameter without existing main event. eventName, eventId", str2, l10);
                                return null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = c9570ve;
                            if (r10 != 0) {
                                r10.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        cursorRawQuery = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (r10 != 0) {
                            r10.close();
                        }
                        throw th;
                    }
                    cursorRawQuery.close();
                    pairCreate = null;
                    if (pairCreate != null) {
                    }
                    this.f35869d.f35744a.mo38001a().m37622p().m38563c("Extra parameter without existing main event. eventName, eventId", str2, l10);
                    return null;
                }
                long j10 = this.f35868c - 1;
                this.f35868c = j10;
                if (j10 <= 0) {
                    C9571w c9571wM38319F1 = this.f35869d.f36236b.m38319F0();
                    c9571wM38319F1.mo37719h();
                    c9571wM38319F1.f35744a.mo38001a().m37629w().m38562b("Clearing complex main event info. appId", str);
                    try {
                        c9571wM38319F1.m38463u0().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e13) {
                        c9571wM38319F1.f35744a.mo38001a().m37621o().m38562b("Error clearing complex main event", e13);
                    }
                } else {
                    this.f35869d.f36236b.m38319F0().m38415F(str, l10, this.f35868c, this.f35866a);
                }
                ArrayList arrayList = new ArrayList();
                for (C2238w6 c2238w6 : this.f35866a.m11168F()) {
                    this.f35869d.f36236b.m38327K0();
                    if (C9219af.m37584r(c2166s6, c2238w6.m11358G()) == null) {
                        arrayList.add(c2238w6);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.f35869d.f35744a.mo38001a().m37622p().m38562b("No unique parameters in main event. eventName", str2);
                } else {
                    arrayList.addAll(listM11168F);
                    listM11168F = arrayList;
                }
                strM11171I = str2;
            } else {
                this.f35867b = l10;
                this.f35866a = c2166s6;
                c9570ve.m38327K0();
                long jLongValue = ((Long) C9219af.m37588v(c2166s6, "_epc", 0L)).longValue();
                this.f35868c = jLongValue;
                if (jLongValue <= 0) {
                    c9271e.f35744a.mo38001a().m37622p().m38562b("Complex event with zero extra param count. eventName", strM11171I);
                } else {
                    c9570ve.m38319F0().m38415F(str, (Long) C9177s.m37507l(l10), this.f35868c, c2166s6);
                }
            }
        }
        C2148r6 c2148r6 = (C2148r6) c2166s6.m10788q();
        c2148r6.m11143R(strM11171I);
        c2148r6.m11140M();
        c2148r6.m11139J(listM11168F);
        return (C2166s6) c2148r6.m10620v();
    }
}
