package org.tum.gis.interSensorService.timeseries;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class TimeseriesCharacterizationTest {

	@Test
	public void defaultConstructorHasDefaults() {
		Timeseries t = new Timeseries();
		assertEquals(0, t.getId());
		assertEquals(0, t.getDataSourceId());
		assertNull(t.getName());
		assertNull(t.getUnitOfMeasure());
	}

	@Test
	public void fullConstructorAssignsAllFields() {
		Timeseries t = new Timeseries(1, 2, "n", "d", "csv", "f", "l", "p", "ot", "u");
		assertEquals(1, t.getId());
		assertEquals(2, t.getDataSourceId());
		assertEquals("n", t.getName());
		assertEquals("d", t.getDescription());
		assertEquals("csv", t.getDataSourceType());
		assertEquals("f", t.getFirstObservation());
		assertEquals("l", t.getLastObservation());
		assertEquals("p", t.getObservationProperty());
		assertEquals("ot", t.getObservationType());
		assertEquals("u", t.getUnitOfMeasure());
	}

	@Test
	public void settersUpdateFields() {
		Timeseries t = new Timeseries();
		t.setId(5);
		t.setDataSourceId(6);
		t.setName("a");
		t.setDescription("b");
		t.setDataSourceType("c");
		t.setFirstObservation("d");
		t.setLastObservation("e");
		t.setObservationProperty("f");
		t.setObservationType("g");
		t.setUnitOfMeasure("h");
		assertEquals(5, t.getId());
		assertEquals(6, t.getDataSourceId());
		assertEquals("a", t.getName());
		assertEquals("b", t.getDescription());
		assertEquals("c", t.getDataSourceType());
		assertEquals("d", t.getFirstObservation());
		assertEquals("e", t.getLastObservation());
		assertEquals("f", t.getObservationProperty());
		assertEquals("g", t.getObservationType());
		assertEquals("h", t.getUnitOfMeasure());
	}
}
