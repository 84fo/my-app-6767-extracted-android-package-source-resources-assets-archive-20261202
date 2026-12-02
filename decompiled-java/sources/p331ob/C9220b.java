package p331ob;

import android.util.Log;
import com.google.android.gms.internal.measurement.C1878cf;
import com.google.android.gms.internal.measurement.C1886d4;
import com.google.android.gms.internal.measurement.C1924f4;
import com.google.android.gms.internal.measurement.C2166s6;
import com.google.android.gms.internal.measurement.C2238w6;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import p519w1.C12396a;

/* JADX INFO: renamed from: ob.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9220b extends AbstractC9237c {

    /* JADX INFO: renamed from: g */
    public final C1886d4 f35015g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9271e f35016h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9220b(C9271e c9271e, String str, int i10, C1886d4 c1886d4) {
        super(str, i10);
        Objects.requireNonNull(c9271e);
        this.f35016h = c9271e;
        this.f35015g = c1886d4;
    }

    @Override // p331ob.AbstractC9237c
    /* JADX INFO: renamed from: a */
    public final int mo37609a() {
        return this.f35015g.m10187G();
    }

    @Override // p331ob.AbstractC9237c
    /* JADX INFO: renamed from: b */
    public final boolean mo37610b() {
        return false;
    }

    @Override // p331ob.AbstractC9237c
    /* JADX INFO: renamed from: c */
    public final boolean mo37611c() {
        return this.f35015g.m10192L();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0285  */
    /* JADX WARN: Code duplicated, block: B:105:0x0293  */
    /* JADX WARN: Code duplicated, block: B:107:0x0299  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:121:0x030a A[EDGE_INSN: B:121:0x030a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121]] */
    /* JADX WARN: Code duplicated, block: B:122:0x032a A[EDGE_INSN: B:122:0x032a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x034a A[EDGE_INSN: B:176:0x034a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x034a A[EDGE_INSN: B:178:0x034a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x034a A[EDGE_INSN: B:187:0x034a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:45:0x0121 A[LOOP:0: B:40:0x00f4->B:45:0x0121, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x015c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0183  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01df  */
    /* JADX WARN: Code duplicated, block: B:81:0x0201  */
    /* JADX WARN: Code duplicated, block: B:86:0x022e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0240  */
    /* JADX WARN: Code duplicated, block: B:97:0x0273  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final boolean m37612k(Long l10, Long l11, C2166s6 c2166s6, long j10, C9272e0 c9272e0, boolean z10) {
        HashSet hashSet;
        Iterator it;
        C12396a c12396a;
        Iterator it2;
        Iterator it3;
        C1924f4 c1924f4;
        boolean z11;
        String strM10533M;
        V v8;
        Boolean boolM37636g;
        Boolean boolM37637h;
        String str;
        Boolean boolM37638i;
        C2238w6 c2238w6;
        Long lValueOf;
        Double dValueOf;
        C1924f4 c1924f5;
        C1878cf.m10167a();
        C9271e c9271e = this.f35016h;
        C9397l7 c9397l7 = c9271e.f35744a;
        C9406m c9406mM38018w = c9397l7.m38018w();
        String str2 = this.f35058a;
        boolean zM38036H = c9406mM38018w.m38036H(str2, C9277e5.f35178G0);
        C1886d4 c1886d4 = this.f35015g;
        long j11 = c1886d4.m10197R() ? c9272e0.f35154e : j10;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (Log.isLoggable(c9397l7.mo38001a().m37631z(), 2)) {
            c9397l7.mo38001a().m37629w().m38564d("Evaluating filter. audience, filter, event", Integer.valueOf(this.f35059b), c1886d4.m10186F() ? Integer.valueOf(c1886d4.m10187G()) : null, c9397l7.m37989D().m38206a(c1886d4.m10188H()));
            c9397l7.mo38001a().m37629w().m38562b("Filter definition", c9271e.f36236b.m38327K0().m37596L(c1886d4));
        }
        if (!c1886d4.m10186F() || c1886d4.m10187G() > 256) {
            c9397l7.mo38001a().m37624r().m38563c("Invalid event filter ID. appId, id", C9227b6.m37616x(str2), String.valueOf(c1886d4.m10186F() ? Integer.valueOf(c1886d4.m10187G()) : null));
            return false;
        }
        Object[] objArr = c1886d4.m10194N() || c1886d4.m10195O() || c1886d4.m10197R();
        if (z10 && objArr != true) {
            c9397l7.mo38001a().m37629w().m38563c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f35059b), c1886d4.m10186F() ? Integer.valueOf(c1886d4.m10187G()) : null);
            return true;
        }
        String strM11171I = c2166s6.m11171I();
        if (!c1886d4.m10192L()) {
            hashSet = new HashSet();
            it = c1886d4.m10189I().iterator();
            while (true) {
                if (it.hasNext()) {
                    c12396a = new C12396a();
                    it2 = c2166s6.m11168F().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = c1886d4.m10189I().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                c1924f4 = (C1924f4) it3.next();
                                if (c1924f4.m10530J() || !c1924f4.m10531K()) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                strM10533M = c1924f4.m10533M();
                                if (strM10533M.isEmpty()) {
                                    v8 = c12396a.get(strM10533M);
                                    if (v8 instanceof Long) {
                                        if (v8 instanceof Double) {
                                            if (v8 instanceof String) {
                                                if (v8 == 0) {
                                                    c9397l7.mo38001a().m37624r().m38563c("Unknown param type. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                    break;
                                                }
                                                c9397l7.mo38001a().m37629w().m38563c("Missing param for filter. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (c1924f4.m10526F()) {
                                                if (c1924f4.m10528H()) {
                                                    c9397l7.mo38001a().m37624r().m38563c("No filter for String param. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                    break;
                                                }
                                                str = (String) v8;
                                                if (C9219af.m37575O(str)) {
                                                    c9397l7.mo38001a().m37624r().m38563c("Invalid param value for number filter. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                    break;
                                                }
                                                boolM37638i = AbstractC9237c.m37638i(str, c1924f4.m10529I());
                                            } else {
                                                boolM37638i = AbstractC9237c.m37635f((String) v8, c1924f4.m10527G(), c9397l7.mo38001a());
                                            }
                                            if (boolM37638i != null) {
                                                break;
                                            }
                                            if (boolM37638i.booleanValue() == z11) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        } else {
                                            if (c1924f4.m10528H()) {
                                                c9397l7.mo38001a().m37624r().m38563c("No number filter for double param. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                break;
                                            }
                                            boolM37637h = AbstractC9237c.m37637h(((Double) v8).doubleValue(), c1924f4.m10529I());
                                            if (boolM37637h != null) {
                                                break;
                                            }
                                            if (boolM37637h.booleanValue() == z11) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (c1924f4.m10528H()) {
                                            c9397l7.mo38001a().m37624r().m38563c("No number filter for long param. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                            break;
                                        }
                                        boolM37636g = AbstractC9237c.m37636g(((Long) v8).longValue(), c1924f4.m10529I());
                                        if (boolM37636g != null) {
                                            break;
                                        }
                                        if (boolM37636g.booleanValue() == z11) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    }
                                } else {
                                    c9397l7.mo38001a().m37624r().m38562b("Event has empty param name. event", c9397l7.m37989D().m38206a(strM11171I));
                                    break;
                                }
                            }
                        } else {
                            c2238w6 = (C2238w6) it2.next();
                            if (!hashSet.contains(c2238w6.m11358G())) {
                                if (c2238w6.m11361J()) {
                                    if (c2238w6.m11365N()) {
                                        if (c2238w6.m11359H()) {
                                            c9397l7.mo38001a().m37624r().m38563c("Unknown value for param. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(c2238w6.m11358G()));
                                            break;
                                        }
                                        c12396a.put(c2238w6.m11358G(), c2238w6.m11360I());
                                    } else {
                                        String strM11358G = c2238w6.m11358G();
                                        if (c2238w6.m11365N()) {
                                            dValueOf = Double.valueOf(c2238w6.m11366O());
                                        } else {
                                            dValueOf = null;
                                        }
                                        c12396a.put(strM11358G, dValueOf);
                                    }
                                } else {
                                    String strM11358G2 = c2238w6.m11358G();
                                    if (c2238w6.m11361J()) {
                                        lValueOf = Long.valueOf(c2238w6.m11362K());
                                    } else {
                                        lValueOf = null;
                                    }
                                    c12396a.put(strM11358G2, lValueOf);
                                }
                            }
                        }
                    }
                } else {
                    c1924f5 = (C1924f4) it.next();
                    if (c1924f5.m10533M().isEmpty()) {
                        c9397l7.mo38001a().m37624r().m38562b("null or empty param name in filter. event", c9397l7.m37989D().m38206a(strM11171I));
                        break;
                    }
                    hashSet.add(c1924f5.m10533M());
                }
            }
        } else {
            Boolean boolM37636g2 = AbstractC9237c.m37636g(j11, c1886d4.m10193M());
            if (boolM37636g2 != null) {
                if (boolM37636g2.booleanValue()) {
                    hashSet = new HashSet();
                    it = c1886d4.m10189I().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            c12396a = new C12396a();
                            it2 = c2166s6.m11168F().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it3 = c1886d4.m10189I().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        c1924f4 = (C1924f4) it3.next();
                                        if (c1924f4.m10530J()) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        strM10533M = c1924f4.m10533M();
                                        if (strM10533M.isEmpty()) {
                                            v8 = c12396a.get(strM10533M);
                                            if (v8 instanceof Long) {
                                                if (v8 instanceof Double) {
                                                    if (v8 instanceof String) {
                                                        if (v8 == 0) {
                                                            c9397l7.mo38001a().m37624r().m38563c("Unknown param type. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                            break;
                                                        }
                                                        c9397l7.mo38001a().m37629w().m38563c("Missing param for filter. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    if (c1924f4.m10526F()) {
                                                        if (c1924f4.m10528H()) {
                                                            c9397l7.mo38001a().m37624r().m38563c("No filter for String param. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                            break;
                                                        }
                                                        str = (String) v8;
                                                        if (C9219af.m37575O(str)) {
                                                            c9397l7.mo38001a().m37624r().m38563c("Invalid param value for number filter. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                            break;
                                                        }
                                                        boolM37638i = AbstractC9237c.m37638i(str, c1924f4.m10529I());
                                                    } else {
                                                        boolM37638i = AbstractC9237c.m37635f((String) v8, c1924f4.m10527G(), c9397l7.mo38001a());
                                                    }
                                                    if (boolM37638i != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolM37638i.booleanValue() == z11) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else if (c1924f4.m10528H()) {
                                                    boolM37637h = AbstractC9237c.m37637h(((Double) v8).doubleValue(), c1924f4.m10529I());
                                                    if (boolM37637h != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolM37637h.booleanValue() == z11) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else {
                                                    c9397l7.mo38001a().m37624r().m38563c("No number filter for double param. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                    break;
                                                }
                                            } else if (c1924f4.m10528H()) {
                                                boolM37636g = AbstractC9237c.m37636g(((Long) v8).longValue(), c1924f4.m10529I());
                                                if (boolM37636g != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolM37636g.booleanValue() == z11) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            } else {
                                                c9397l7.mo38001a().m37624r().m38563c("No number filter for long param. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(strM10533M));
                                                break;
                                            }
                                        } else {
                                            c9397l7.mo38001a().m37624r().m38562b("Event has empty param name. event", c9397l7.m37989D().m38206a(strM11171I));
                                            break;
                                        }
                                    }
                                } else {
                                    c2238w6 = (C2238w6) it2.next();
                                    if (!hashSet.contains(c2238w6.m11358G())) {
                                        if (c2238w6.m11361J()) {
                                            if (c2238w6.m11365N()) {
                                                if (c2238w6.m11359H()) {
                                                    c9397l7.mo38001a().m37624r().m38563c("Unknown value for param. event, param", c9397l7.m37989D().m38206a(strM11171I), c9397l7.m37989D().m38207b(c2238w6.m11358G()));
                                                    break;
                                                }
                                                c12396a.put(c2238w6.m11358G(), c2238w6.m11360I());
                                            } else {
                                                String strM11358G3 = c2238w6.m11358G();
                                                if (c2238w6.m11365N()) {
                                                    dValueOf = Double.valueOf(c2238w6.m11366O());
                                                } else {
                                                    dValueOf = null;
                                                }
                                                c12396a.put(strM11358G3, dValueOf);
                                            }
                                        } else {
                                            String strM11358G4 = c2238w6.m11358G();
                                            if (c2238w6.m11361J()) {
                                                lValueOf = Long.valueOf(c2238w6.m11362K());
                                            } else {
                                                lValueOf = null;
                                            }
                                            c12396a.put(strM11358G4, lValueOf);
                                        }
                                    }
                                }
                            }
                        } else {
                            c1924f5 = (C1924f4) it.next();
                            if (c1924f5.m10533M().isEmpty()) {
                                c9397l7.mo38001a().m37624r().m38562b("null or empty param name in filter. event", c9397l7.m37989D().m38206a(strM11171I));
                                break;
                            }
                            hashSet.add(c1924f5.m10533M());
                        }
                    }
                } else {
                    bool = Boolean.FALSE;
                }
            }
        }
        c9397l7.mo38001a().m37629w().m38562b("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f35060c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.f35061d = bool2;
        if (objArr != false && c2166s6.m11172J()) {
            Long lValueOf2 = Long.valueOf(c2166s6.m11173K());
            if (c1886d4.m10195O()) {
                if (zM38036H && c1886d4.m10192L()) {
                    lValueOf2 = l10;
                }
                this.f35063f = lValueOf2;
            } else {
                if (zM38036H && c1886d4.m10192L()) {
                    lValueOf2 = l11;
                }
                this.f35062e = lValueOf2;
            }
        }
        return true;
    }
}
