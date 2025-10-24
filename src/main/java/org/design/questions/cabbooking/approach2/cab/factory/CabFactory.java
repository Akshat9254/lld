package org.design.questions.cabbooking.approach2.cab.factory;

import org.design.questions.cabbooking.approach2.cab.models.Cab;
import org.design.questions.cabbooking.approach2.cab.models.HatchBack;
import org.design.questions.cabbooking.approach2.cab.models.Sedan;
import org.design.questions.cabbooking.approach2.common.models.Driver;
import org.design.questions.cabbooking.approach2.common.models.Location;

import java.math.BigDecimal;
import java.util.List;

public class CabFactory {
    private static CabFactory instance;
    private CabFactory() {}

    public static CabFactory getInstance() {
        if (instance == null) {
            instance = new CabFactory();
        }

        return instance;
    }

    public List<Cab> createCabsWithDriver() {
        Cab hatchBack1 = new HatchBack("H1", new Location(BigDecimal.valueOf(1), BigDecimal.valueOf(1)));
        Cab hatchBack2 = new HatchBack("H2", new Location(BigDecimal.valueOf(2), BigDecimal.valueOf(2)));
        Cab sedan1 = new Sedan("S1", new Location(BigDecimal.valueOf(3), BigDecimal.valueOf(3)));
        Cab sedan2 = new HatchBack("S2", new Location(BigDecimal.valueOf(4), BigDecimal.valueOf(4)));
        Cab suv1 = new HatchBack("SV1", new Location(BigDecimal.valueOf(5), BigDecimal.valueOf(5)));

        Driver d1 = new Driver("D1");
        Driver d2 = new Driver("D2");
        Driver d3 = new Driver("D3");
        Driver d4 = new Driver("D4");
        Driver d5 = new Driver("D5");

        hatchBack1.setDriver(d1); d1.setCab(hatchBack1);
        hatchBack2.setDriver(d2); d1.setCab(hatchBack2);
        sedan1.setDriver(d3); d1.setCab(sedan1);
        sedan2.setDriver(d4); d1.setCab(sedan2);
        suv1.setDriver(d5); d1.setCab(suv1);

        return List.of(hatchBack1, hatchBack2, sedan1, sedan2, suv1);
    }
}
