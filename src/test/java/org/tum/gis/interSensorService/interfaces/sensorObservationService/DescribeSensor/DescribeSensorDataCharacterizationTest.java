package org.tum.gis.interSensorService.interfaces.sensorObservationService.DescribeSensor;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.tum.gis.interSensorService.interfaces.sensorObservationService.DescribeSensor.data.contact.Address;
import org.tum.gis.interSensorService.interfaces.sensorObservationService.DescribeSensor.position.Vector;

public class DescribeSensorDataCharacterizationTest {

	@Test
	public void addressDefaults() {
		Address a = new Address();
		assertEquals("Arcisstrasse 21", a.getDeliveryPoint());
		assertEquals("Munich", a.getCity());
		assertEquals("80333", a.getPostalCode());
		assertEquals("Germany", a.getCountry());
		assertEquals("kanishk.chaturvedi@tum.de", a.getElectronicMailAddress());
	}

	@Test
	public void addressConstructorAndSetters() {
		Address a = new Address("d", "c", "p", "k", "e");
		assertEquals("d", a.getDeliveryPoint());
		a.setCity("X");
		assertEquals("X", a.getCity());
	}

	@Test
	public void vectorGettersOverwriteCoordinatesWithHardcodedValues() {
		Vector v = new Vector();
		assertEquals("easting", v.getCoordinatex().getName());
		assertEquals("x", v.getCoordinatex().getQuantity().getAxisID());
		assertEquals("degree", v.getCoordinatex().getQuantity().getUom().getCode());
		assertEquals(0.012025, v.getCoordinatex().getQuantity().getValue(), 0.0);
		assertEquals("northing", v.getCoordinatey().getName());
		assertEquals(51.538395, v.getCoordinatey().getQuantity().getValue(), 0.0);
		assertEquals("altitude", v.getCoordinatez().getName());
		assertEquals("m", v.getCoordinatez().getQuantity().getUom().getCode());
		assertEquals(0.0, v.getCoordinatez().getQuantity().getValue(), 0.0);
	}
}
