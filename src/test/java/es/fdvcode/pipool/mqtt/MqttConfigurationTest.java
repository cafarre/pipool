package es.fdvcode.pipool.mqtt;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.junit.jupiter.api.Test;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.test.util.ReflectionTestUtils;

class MqttConfigurationTest {

	@Test
	void mqttClientFactoryEnablesAutomaticReconnectAndTimeouts() {
		MqttConfiguration config = new MqttConfiguration();
		ReflectionTestUtils.setField(config, "urlMqttBroker", "10.0.1.20:1883");
		ReflectionTestUtils.setField(config, "topicPrefixShelly", "shellies");
		ReflectionTestUtils.setField(config, "topicPrefixHA", "homeassistant");
		ReflectionTestUtils.setField(config, "mqttUser", "user");
		ReflectionTestUtils.setField(config, "mqttPassword", "pass");

		MqttPahoClientFactory factory = config.mqttClientFactory();
		MqttConnectOptions options = factory.getConnectionOptions();

		assertArrayEquals(new String[] { "tcp://10.0.1.20:1883" }, options.getServerURIs());
		assertTrue(options.isCleanSession());
		assertTrue(options.isAutomaticReconnect());
		assertEquals(10, options.getConnectionTimeout());
		assertEquals(30000, options.getMaxReconnectDelay());
		assertEquals(90, options.getKeepAliveInterval());
	}

	@Test
	void inboundAdapterConfiguresHeartbeatAndBombaTopics() {
		MqttConfiguration config = new MqttConfiguration();
		ReflectionTestUtils.setField(config, "urlMqttBroker", "10.0.1.20:1883");
		ReflectionTestUtils.setField(config, "topicPrefixShelly", "shellies");
		ReflectionTestUtils.setField(config, "topicPrefixHA", "homeassistant");
		ReflectionTestUtils.setField(config, "mqttUser", "user");
		ReflectionTestUtils.setField(config, "mqttPassword", "pass");

		MqttPahoClientFactory factory = config.mqttClientFactory();
		MqttPahoMessageDrivenChannelAdapter adapter =
				(MqttPahoMessageDrivenChannelAdapter) config.inbound(factory);

		assertTrue(Arrays.asList(adapter.getTopic()).contains("homeassistant/heartbeat"));
		assertTrue(Arrays.asList(adapter.getTopic()).contains("homeassistant/switch/pipool_rele_bomba/#"));
	}
}
