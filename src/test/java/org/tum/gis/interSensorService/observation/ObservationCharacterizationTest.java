package org.tum.gis.interSensorService.observation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

public class ObservationCharacterizationTest {

	@Test
	public void defaultsAreZeroOrNull() {
		Observation o = new Observation();
		assertEquals(0.0, o.getValue(), 0.0);
		assertEquals(0, o.getIntValue());
		assertFalse(o.isBoolValue());
		assertNull(o.getStrValue());
		assertNull(o.getGeomValue());
	}

	@Test
	public void typedConstructorsSetOnlyTheirValue() {
		assertEquals(2.5, new Observation("t", 2.5).getValue(), 0.0);
		assertEquals("s", new Observation("t", "s").getStrValue());
		assertEquals(7, new Observation("t", 7).getIntValue());
		assertTrue(new Observation("t", true).isBoolValue());
		List<Double> g = Arrays.asList(1.0, 2.0);
		assertEquals(g, new Observation("t", g).getGeomValue());
	}

	@Test
	public void settersUpdateValues() {
		Observation o = new Observation();
		o.setValue(1.5);
		o.setIntValue(3);
		o.setBoolValue(true);
		o.setStrValue("x");
		o.setGeomValue(Arrays.asList(4.0));
		assertEquals(1.5, o.getValue(), 0.0);
		assertEquals(3, o.getIntValue());
		assertTrue(o.isBoolValue());
		assertEquals("x", o.getStrValue());
		assertEquals(Arrays.asList(4.0), o.getGeomValue());
	}
}
