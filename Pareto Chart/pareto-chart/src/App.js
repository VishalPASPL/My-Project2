// import React, { Component } from 'react';
// import CanvasJSReact from '@canvasjs/react-charts';
// // var CanvasJSReact = require('@canvasjs/react-charts');

// var CanvasJS = CanvasJSReact.CanvasJS;
// var CanvasJSChart = CanvasJSReact.CanvasJSChart;

// class App extends Component {
// 	constructor() {
// 		super();
// 		this.createPareto = this.createPareto.bind(this);
// 	}
// 	componentDidMount() {
// 		this.createPareto();
// 	}
// 	createPareto() {
// 		var dps = [];
// 		var chart = this.chart;
// 		var yValue, yTotal = 0, yPercent = 0;
// 		for (var i = 0; i < chart.data[0].dataPoints.length; i++) {
// 			yTotal += chart.data[0].dataPoints[i].y;
// 		}
// 		for (var i = 0; i < chart.data[0].dataPoints.length; i++) {
// 			yValue = chart.data[0].dataPoints[i].y;
// 			yPercent += (yValue / yTotal) * 100;
// 			dps.push({ label: chart.data[0].dataPoints[i].label, y: yPercent });
// 		}
// 		chart.addTo('data', { type: 'line', yValueFormatString: '0.##"%"', dataPoints: dps });
// 		chart.data[1].set('axisYType', 'secondary', false);
// 		chart.axisY[0].set('maximum', Math.round(yTotal / 20) * 20);
// 		chart.axisY2[0].set('maximum', 100);
// 	}
// 	render() {
// 		const options = {
// 			title: {
// 				text: 'Audit Type wise data',
// 			},
// 			axisX: {
// 				title: 'Audit Types',
// 			},
// 			axisY: {
// 				title: 'Number of Audits',
// 				lineColor: '#4F81BC',
// 				tickColor: '#4F81BC',
// 				labelFontColor: '#4F81BC',
// 			},
// 			axisY2: {
// 				title: 'Percent',
// 				suffix: '%',
// 				lineColor: '#C0504E',
// 				tickColor: '#C0504E',
// 				labelFontColor: '#C0504E',
// 			},
// 			data: [
// 				{
// 					type: 'column',
// 					dataPoints: [
// 						{ label: 'Concurrent', y: 104 },
// 						{ label: 'RBIA', y: 42 },
// 						{ label: 'Concurrent 2', y: 20 },
// 						{ label: 'RBIA 2', y: 10 },
// 						{ label: 'Concurrent 3', y: 4 },
// 						{ label: 'RBIA 3', y: 14 },
// 					],
// 				},
// 			],
// 		};
// 		return (
// 			<div>
// 				<CanvasJSChart options={options} onRef={(ref) => (this.chart = ref)} />
// 			</div>
// 		);
// 	}
// }
// export default App;
import React, { Component } from 'react';
import CanvasJSReact from '@canvasjs/react-charts';

var CanvasJS = CanvasJSReact.CanvasJS;
var CanvasJSChart = CanvasJSReact.CanvasJSChart;

class App extends Component {
	constructor() {
		super();
		this.createPareto = this.createPareto.bind(this);
	}
	componentDidMount() {
		this.createPareto();
	}
	createPareto() {
		var dps = [];
		var chart = this.chart;
		var yValue, yTotal = 0, yPercent = 0;

		// Calculate total for the column chart
		for (var i = 0; i < chart.data[0].dataPoints.length; i++) {
			yTotal += chart.data[0].dataPoints[i].y;
		}
		
		// Calculate cumulative percentages
		for (var i = 0; i < chart.data[0].dataPoints.length; i++) {
			yValue = chart.data[0].dataPoints[i].y;
			yPercent += (yValue / yTotal) * 100;
			dps.push({ label: chart.data[0].dataPoints[i].label, y: yPercent });
		}
		
		// Add only one line (cumulative percentage)
		chart.addTo('data', {
			type: 'line',
			name: 'Cumulative Percentage', // Add name for the line
			yValueFormatString: '0.##"%"',
			dataPoints: dps
		});
		
		// // Set up secondary Y-axis for the line
		// chart.data[1].set('axisYType', 'secondary', false);
		// chart.axisY[0].set('maximum', Math.round(yTotal / 20) * 20);
		// // chart.axisY2[0].set('maximum', 100);
	}
	render() {
		const options = {
			title: {
				text: 'Audit Type Wise Data',
			},
			axisX: {
				title: 'Audit Types',
			},
			axisY: {
				title: 'Number of Audits',
				lineColor: '#4F81BC',
				tickColor: '#4F81BC',
				labelFontColor: '#4F81BC',
			},
			axisY2: {
				title: 'Percent',
				suffix: '%',
				lineColor: '#C0504E',
				tickColor: '#C0504E',
				labelFontColor: '#C0504E',
			},
			data: [
				{
					type: 'column',
					name: 'Number of Audits', // Add name for the column
					dataPoints: [
						{ label: 'Concurrent', y: 104 },
						{ label: 'RBIA', y: 42 },
						{ label: 'Concurrent 2', y: 20 },
						{ label: 'RBIA 2', y: 10 },
						{ label: 'Concurrent 3', y: 4 },
						{ label: 'RBIA 3', y: 14 },
					],
				},
			],
		};
		return (
			<>
			<div>
				<CanvasJSChart options={options} onRef={(ref) => (this.chart = ref)} />
			</div>
			<div>
			<CanvasJSChart options={options} onRef={(ref) => (this.chart = ref)} />
		</div>
		<div>
		<CanvasJSChart options={options} onRef={(ref) => (this.chart = ref)} />
	</div>
	</>
		);
	}
}
export default App;